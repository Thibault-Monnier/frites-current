package opmodes.marceau;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import utils.TelemetryHandler;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.SerialNumber;


public class SimpleTeleOp extends OpMode{

    private DcMotor fl;
    private DcMotor fr;
    private DcMotor bl;
    private DcMotor br;
    @Override
    public void init() {
        TelemetryHandler.addData("Hello, I am SimpleTeleOp");
        fl = hardwareMap.get(DcMotor.class, (SerialNumber) fl);
        fr = hardwareMap.get(DcMotor.class, (SerialNumber) fr);
        bl = hardwareMap.get(DcMotor.class, (SerialNumber) bl);
        br = hardwareMap.get(DcMotor.class, (SerialNumber) br);
    }
    public void loop() {



    }
}
