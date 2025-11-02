package KI306.Stebivka.Lab2;

/** Клас Speed обєкт якого буде полем для класу Conditioner
 *
 */
class Speed {
    private int speed; /** Поле: Швидкість*/

    /** Конструктор з параметром
     *
     * @param speed
     */
    public Speed(int speed) { this.speed = speed; }

    /** Гетер і сетер для класу Speed*/
    public int getSpeed() { return speed; }
    public void setSpeed(int speed) { this.speed = speed; }
}

