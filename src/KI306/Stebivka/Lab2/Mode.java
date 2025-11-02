package KI306.Stebivka.Lab2;

/** Клас Mode обєкт якого буде полем для класу Conditioner
 *
 */
class Mode {
    private String modeName; /**Поле: Назва режиму*/
    private int temperature; /**Поле: Температура*/

    /** Конструктор з параметрами
     *
     * @param modeName
     * @param temperature
     */
    public Mode(String modeName, int temperature)
    { this.modeName = modeName; this.temperature = temperature; }

    /** Гетери сетери для полів
     *
     * @return modeName
     * @return temperature
     */
    public String getModeName() { return modeName; }
    public void setModeName(String modeName) { this.modeName = modeName; }
    public int getTemperature() { return temperature; }
    public void setTemperature(int temperature) { this.temperature = temperature; }
}

