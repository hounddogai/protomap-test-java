package com.acme.finance.taxops.taxreturn.snapshot;

import java.util.List;

public record TieredRollingTaxReturnReservationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RollingTaxReturnReservationAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RollingTaxReturnReservation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
