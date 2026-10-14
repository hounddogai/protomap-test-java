package com.acme.finance.regreport.filing.summary;

public record MinimumFilingReservationAdjuster(double minimum) implements FilingReservationFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FilingReservation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
