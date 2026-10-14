package com.acme.finance.taxops.taxreturn.snapshot;

public record PercentRollingTaxReturnReservationAdjuster(
        double percent) implements RollingTaxReturnReservationAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingTaxReturnReservation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
