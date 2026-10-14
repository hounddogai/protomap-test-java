package com.acme.finance.taxops.taxlot.profile;

public record MinimumTaxLotReservationAdjuster(double minimum) implements TaxLotReservationAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TaxLotReservation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
