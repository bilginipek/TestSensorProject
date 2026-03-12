# 🌟 TestSensorProject 🌟

![Java](https://img.shields.io/badge/Java-17-brightgreen?style=for-the-badge)


📍 **TestSensorProject** is a Java application that processes and calibrates data from multiple sensors commonly found in mobile phones and IoT devices.  
It demonstrates **method overloading, sensor calibration, and sensor fusion** in a clean and structured way.

---

## 🎯 Features

- **Overloaded methods for sensor calibration**
  1. `calibrateSensor(double rawValue, String sensorType)`  
     - Calibrates a single sensor reading based on type (accelerometer, gyroscope, magnetometer).  
     - Example formulas:  
       - Accelerometer: `calibrated = rawValue × 0.98 + 0.02`  
       - Gyroscope: `calibrated = rawValue × 1.02 - 0.01`  
       - Other sensors: `calibrated = (rawValue - 0.5) × 1.1`
  
  2. `calibrateSensor(double[] rawValues, long[] timestamps, String sensorType)`  
     - Processes multiple readings with timestamps to correct **time-based drift**.  
     - Example formula: `calibrated[i] = rawValues[i] - (0.001 × timeOffset)`

  3. `calibrateSensor(double[] accelerometerData, double[] gyroscopeData, double[] magnetometerData)`  
     - Performs **sensor fusion** using a complementary filter for **accurate orientation tracking**.  
     - Calculation example:
       ```
       accelPitch = atan2(accelerometer[i], sqrt(gyroscope[i]^2 + magnetometer[i]^2))
       gyroPitch = gyroscope[i] × 0.01
       magnetoYaw = magnetometer[i]
       fusedOrientation[i] = alpha × (accelPitch + gyroPitch) + (1 - alpha) × magnetoYaw
       alpha = 0.98
       ```

---

## 🧪 Testing

The `TestSensor` class contains the `main` method to test all sensor calibration methods:  

- Random values are generated for sensor readings that are not provided.  
- Outputs include calibrated values and fused orientation arrays.  

---

## 🚀 How to Run

Clone the repository:  
```bash
git clone https://github.com/ipekbilgin/TestSensorProject.git
cd TestSensorProject
javac TestSensor.java
java TestSensor
```