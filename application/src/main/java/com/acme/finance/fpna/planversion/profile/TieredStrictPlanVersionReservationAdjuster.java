package com.acme.finance.fpna.planversion.profile;

import java.util.List;

public record TieredStrictPlanVersionReservationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements StrictPlanVersionReservationStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(StrictPlanVersionReservation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
