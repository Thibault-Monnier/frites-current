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

    public SimpleTeleOp(DcMotor fl, DcMotor fr, DcMotor bl, DcMotor br) {
        this.fl = fl;
        this.fr = fr;
        this.bl = bl;
        this.br = br;
    }

    @Override
    public void init() {
        TelemetryHandler.addLine("- Hello, I am SimpleTeleOp");
        fl = hardwareMap.get(DcMotor.class, "fl");
        fr = hardwareMap.get(DcMotor.class, "fr");
        bl = hardwareMap.get(DcMotor.class, "bl");
        br = hardwareMap.get(DcMotor.class, "br");
    }
    public void loop() {
        double motorPower = -gamepad1.left_stick_y;
        fl.setPower(motorPower);
        fr.setPower(motorPower);
        bl.setPower(motorPower);
        br.setPower(motorPower);

        double motorTurn = gamepad1.left_stick_x;
        fl.setPower(-motorTurn);
        fr.setPower(motorTurn);
        bl.setPower(-motorTurn);
        br.setPower(motorTurn);

        TelemetryHandler.addData("Front Left :", fl.getPower());
        TelemetryHandler.addData("Front Right :", fr.getPower());
        TelemetryHandler.addData("Back Left :", bl.getPower());
        TelemetryHandler.addData("Back Right :", br.getPower());






    }
}
