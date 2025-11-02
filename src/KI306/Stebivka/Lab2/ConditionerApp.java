package KI306.Stebivka.Lab2;

import java.io.IOException;

/**
 *
 Клас для запуску програми
 @author Стебівка Григорій
 @version 1.0
 @since 10.2025
 */
public class  ConditionerApp {
    public static void main(String[] args) {
        try {
            Conditioner cond = new Conditioner(
                    new Mode("Охолодження", 22),
                    new Speed(3),
                    new Model("LG SmartCool", 2024, "LG Electronics")
            );

            cond.turnOn();
            cond.changeMode("Обігрів");
            cond.setTemperature(25);
            cond.setFanSpeed(4);

            System.out.println("\nПоточний стан кондиціонера:");
            cond.showStatus();

            cond.startCooling();
            Thread.sleep(1000);
            cond.decreaseTemperature();
            cond.turnOff();
            cond.showStatus();
            cond.stopCooling();

            cond.close();
            // Обробляє одразу два типи винятків — IOException (помилка вводу/виводу)
            // і InterruptedException (переривання потоку).
            // Якщо виникне будь-який з них, виводиться стек викликів для діагностики.
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }
}

