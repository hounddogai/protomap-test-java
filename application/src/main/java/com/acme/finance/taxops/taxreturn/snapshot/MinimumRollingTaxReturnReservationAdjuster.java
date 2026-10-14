package com.acme.finance.taxops.taxreturn.snapshot;

public record MinimumRollingTaxReturnReservationAdjuster(
        double minimum) implements RollingTaxReturnReservationAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingTaxReturnReservation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
