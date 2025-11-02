package KI306.Stebivka.Lab2;

/** Клас Model обєкт якого буде полем для класу Conditioner
 *
 */
class Model {
    private String modelName; /**Поле: Назва моделі*/
    private int year; /**Поле: Рік виготовлення*/
    private String company; /**Поле: Виготовлено в компанії: */

    /** Конструктор з параметрами
     *
     * @param modelName
     * @param year
     * @param company
     */
    public Model(String modelName, int year, String company) { this.modelName = modelName; this.year = year; this.company = company; }

    /** Гетери */
    public String getModelName() { return modelName; }
    public int getYear() { return year; }
    public String getCompany() { return company; }
}