/**
 * Клас, що представляє повний квадрат чисел Фібоначчі.
 * <p>
 *     Складається з полів порядкове число та значення, методів конструктор та гетери.
 * </p>
 */
public class FullSquare{
    /** Порядковий номер числа. */
    private final int sequence_number;

    /** Значення числа. */
    private final long value;

    /**
     * Конструктор (створює об'єкт).
     *
     * @param sequence_number Порядковий номер числа.
     * @param value Значення числа.
     */
    public FullSquare(int sequence_number, long value){
        this.sequence_number = sequence_number;
        this.value = value;
    }

    /**
     * Гетер для порядкового номеру.
     *
     * @return sequence_number;
     */
    public int getSequence_number() {
        return sequence_number;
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
