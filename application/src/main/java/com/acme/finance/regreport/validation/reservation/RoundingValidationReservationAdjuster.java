package com.acme.finance.regreport.validation.reservation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingValidationReservationAdjuster(double step) implements ValidationReservationModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ValidationReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
