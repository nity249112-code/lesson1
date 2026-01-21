
package frc.robot;

import com.ctre.phoenix.motorcontrol.can.TalonSRX;

import com.ctre.phoenix.motorcontrol.can.TalonSRX;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj.PS5Controller;
import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj.motorcontrol.Talon;
import com.ctre.phoenix.motorcontrol.ControlMode;

public class Robot extends TimedRobot {
  private TalonSRX leftmotor1 = new TalonSRX(10);
  private TalonSRX leftmotor2 = new TalonSRX(11);
  private TalonSRX rightmotor1 = new TalonSRX(12);
  private TalonSRX rightmotor2 = new TalonSRX(13);
private PS5Controller joy1 = new PS5Controller(1);
private double startTime;
  public Robot() {
    
  }

  @Override
  public void robotPeriodic() {}

  @Override
  public void autonomousInit() {
    this.startTime = Timer.getFPGATimestamp();
  }
  @Override
  public void autonomousPeriodic() {
  
  double time = Timer.getFPGATimestamp();
  if (time - startTime < 3){
  leftmotor1.set(ControlMode.PercentOutput,0.6);
  leftmotor2.set(ControlMode.PercentOutput,0.6);
  rightmotor1.set(ControlMode.PercentOutput,-0.6);
  rightmotor2.set(ControlMode.PercentOutput,-0.6);


  } else {
    leftmotor1.set(ControlMode.PercentOutput,0);
    leftmotor2.set(ControlMode.PercentOutput,0);
    rightmotor1.set(ControlMode.PercentOutput,0);
    rightmotor2.set(ControlMode.PercentOutput,0);
  }
}
  @Override
  public void teleopInit() {}

  @Override
  public void teleopPeriodic() {
double speed = - joy1.getRawAxis(1) * 0.6;
double turn = joy1.getRawAxis(4) * 0.3;

double left = speed + turn;
double right = speed - turn;
leftmotor1.set(ControlMode.PercentOutput,left);
leftmotor2.set(ControlMode.PercentOutput,left);
rightmotor1.set(ControlMode.PercentOutput,-right);
rightmotor2.set(ControlMode.PercentOutput,-right);
  }
  @Override
  public void disabledInit() {}

  @Override
  public void disabledPeriodic() {}

  @Override
  public void testInit() {}

  @Override
  public void testPeriodic() {}

  @Override
  public void simulationInit() {}

  @Override
  public void simulationPeriodic() {}
}
