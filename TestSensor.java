
import java.util.Random;

public class TestSensor {

    public static void main(String[] args) {

        Sensor sensor = new Sensor();
        Random rand = new Random();

        
        double rawValue = rand.nextDouble() * 10;
        System.out.printf("Calibrated value for accelerometer: %.2f\n",sensor.calibrateSensor(rawValue, "accelerometer"));

        
        double[] rawValues = {rand.nextDouble(), rand.nextDouble(), rand.nextDouble()};
        long[] timeStamps = {1000, 2000, 3000};

        double[] calibratedValues = sensor.calibrateSensor(rawValues, timeStamps, "temperature");

        for(int i = 0; i < calibratedValues.length; i++) {
            System.out.printf("Calibrated temprature[%d]: %.2f\n",i,calibratedValues[i]);
        }

       
        double[] accel = {rand.nextDouble(), rand.nextDouble(), rand.nextDouble()};
        double[] gyro = {rand.nextDouble(), rand.nextDouble(), rand.nextDouble()};
        double[] magnet = {rand.nextDouble(), rand.nextDouble(), rand.nextDouble()};

        double[] fusedOrientation = sensor.calibrateSensor(accel, gyro, magnet);

        for(int i = 0; i < fusedOrientation.length; i++) {
            System.out.printf("Fused Orientation[%d]: %.2f\n",i,fusedOrientation[i]);
        }
    }
}

class Sensor {

    
    public double calibrateSensor(double rawValue, String sensorType) {

        if(sensorType.equals("accelerometer"))
            return rawValue * 0.98 + 0.02;

        else if(sensorType.equals("gyroscope"))
            return rawValue * 1.02 - 0.01;

        else
            return (rawValue - 0.5) * 1.1;
    }

   
    public double[] calibrateSensor(double[] rawValues, long[] timestamps, String sensorType) {

        double[] calibrated = new double[rawValues.length];

        for(int i = 0; i < rawValues.length; i++) {

            long timeOffset = timestamps[i] - timestamps[0];

            calibrated[i] = rawValues[i] - (0.001 * timeOffset);
        }

        return calibrated;
    }

   
    public double[] calibrateSensor(double[] accelerometerData, double[] gyroscopeData, double[] magnetometerData) {

        double alpha = 0.98;
        double[] fusedOrientation = new double[accelerometerData.length];

        for(int i = 0; i < accelerometerData.length; i++) {

            double accelPitch = Math.atan2(accelerometerData[i],
                    Math.sqrt(gyroscopeData[i]*gyroscopeData[i] + magnetometerData[i]*magnetometerData[i]));

            double gyroPitch = gyroscopeData[i] * 0.01;

            double magnetYaw = magnetometerData[i];

            fusedOrientation[i] = alpha * (accelPitch + gyroPitch)
                    + (1 - alpha) * magnetYaw;
        }

        return fusedOrientation;
    }
}

