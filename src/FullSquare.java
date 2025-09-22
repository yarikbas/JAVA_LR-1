/**
 * Клас, що представляє повний квадрат чисел Фібоначчі.
 * <p>
 *     Складається з полів порядкове число та значення, методів конструктор та гетери.
 * </p>
 */
public class FullSquare{
    /** Порядковий номер числа. */
    private final int sequenceNumber;

    /** Значення числа. */
    private final long value;

    /**
     * Конструктор (створює об'єкт).
     *
     * @param sequenceNumber Порядковий номер числа.
     * @param value Значення числа.
     */
    public FullSquare(int sequenceNumber, long value){
        this.sequenceNumber = sequenceNumber;
        this.value = value;
    }

    /**
     * Гетер для порядкового номеру.
     *
     * @return sequenceNumber;
     */
    public int getSequenceNumber() {
        return sequenceNumber;
    }
    /**
     * Гетер для значення.
     *
     * @return value;
     */
    public long getValue() {
        return value;
    }
}
