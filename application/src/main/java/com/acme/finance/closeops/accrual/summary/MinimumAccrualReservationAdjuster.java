package com.acme.finance.closeops.accrual.summary;

public record MinimumAccrualReservationAdjuster(double minimum) implements AccrualReservationFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AccrualReservation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
