package com.acme.finance.taxops.taxreturn.snapshot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingTaxReturnReservationAdjuster(double step) implements RollingTaxReturnReservationAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingTaxReturnReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
