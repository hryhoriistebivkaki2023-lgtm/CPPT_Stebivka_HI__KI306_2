package KI306.Stebivka.Lab2;

import java.io.*;

/**
 * Клас Conditioner описує роботу кондиціонера.
 */
public class  Conditioner  {

    private Mode mode;        /** режим роботи      */
    private Speed fanSpeed;   /** швидкість вентилятора */
    private Model model;      /** модель          */
    private boolean isOn;     /** стан кондиціонера */
    private PrintWriter log;  /** лог-файл   */

    /** Конструктор з параметрами */
    public Conditioner(Mode mode, Speed fanSpeed, Model model) throws IOException {
        // ---- Глибоке копіювання об'єктів ----
        this.mode = new Mode(mode.getModeName(), mode.getTemperature());
        this.fanSpeed = new Speed(fanSpeed.getSpeed());
        this.model = new Model(model.getModelName(), model.getYear(), model.getCompany());
        this.isOn = false;

        /** ---- Логування сесії ---*/
        this.log = new PrintWriter(new FileWriter("Conditioner_log.txt", true));
        log.println("\n==========================================");
        log.println("        НОВА СЕСІЯ КОНДИЦІОНЕРА");
        log.println("Дата запуску: " + java.time.LocalDateTime.now());
        log.println("Модель: " + this.model.getModelName() + " (" + this.model.getYear() + ")");
        log.println("Виробник: " + this.model.getCompany());
        log.println("==========================================");
        log.flush();

        log("Створено новий кондиціонер");
    }

    /** Конструктор за замовчуванням */
    public Conditioner() throws IOException {
        this(
                new Mode("Охолодження", 22),
                new Speed(3),
                new Model("LG SmartCool", 2024, "LG Electronics")
        );
    }

    /** Увімкнення кондиціонера*/
    public void turnOn() { if (!isOn) { isOn = true; log("Кондиціонер увімкнено."); } else log("Кондиціонер вже увімкнений."); }
    /** Вимкнення кондиціонера*/
    public void turnOff() { if (isOn) { isOn = false; log("Кондиціонер вимкнено."); } else log("Кондиціонер вже вимкнений."); }
    /** Встанвити температуру, Якщо темпертура менше 16 встановиться 16, якщо більше 30 встанивиться 30*/
    public void setTemperature(int temperature) { if (temperature < 16) temperature = 16; if (temperature > 30) temperature = 30; mode.setTemperature(temperature); log("Температура встановлена на " + temperature + "°C"); }
    /** Змінити режим " Режим міняється як параметр String"*/
    public void changeMode(String newMode) { mode.setModeName(newMode); log("Режим змінено на: " + newMode); }
    /** Встановити швидкість вентилятора*/
    public void setFanSpeed(int speed) { fanSpeed.setSpeed(speed); log("Швидкість вентилятора встановлена на " + speed); }
    /** Виведення статусу обєкта кондиціонер*/
    public void showStatus() {
        System.out.println("=== Стан кондиціонера ===");
        System.out.println("Модель: " + model.getModelName());
        System.out.println("Рік: " + model.getYear());
        System.out.println("Виробник: " + model.getCompany());
        System.out.println("Режим: " + mode.getModeName());
        System.out.println("Температура: " + mode.getTemperature() + "°C");
        System.out.println("Швидкість вентилятора: " + fanSpeed.getSpeed());
        System.out.println("Стан: " + (isOn ? "Увімкнено" : "Вимкнено"));
        System.out.println("==========================");
    }
    /** Почати обдувати "Якщо кондиціонер увімкнено"*/
    public void startCooling() { if (!isOn) log("Неможливо охолоджувати/гріти — кондиціонер вимкнено!"); else if (!mode.getModeName().equalsIgnoreCase("Охолодження")) log("Поточний режим (" + mode.getModeName() + ") не підтримує охолодження!"); else log("Охолодження розпочато при температурі " + mode.getTemperature() + "°C"); }

    /** Завершити обдування "При умові що кондиціонер включено"*/
    public void stopCooling() { if (!isOn) log("Неможливо зупинити охолодження — кондиціонер вимкнений!"); else log("Охолодження завершено."); }

    /**Збільшити температуру на 1*/
    public void increaseTemperature() { setTemperature(mode.getTemperature() + 1); }

    /** Зменшити температуру на 1*/
    public void decreaseTemperature() { setTemperature(mode.getTemperature() - 1); }

    /** Показати поточну температуру*/
    public int getCurrentTemperature() { return mode.getTemperature(); }

    /**власний метод для ведення журналу подій (логування).*/
    private void log(String message) { log.println("[" + java.time.LocalTime.now() + "] " + message); log.flush(); }

    /**Закриття файлу логів*/
    public void close() { log("Закриття файлу логів."); log.println("------------------------------------------"); log.flush(); log.close(); }
}







