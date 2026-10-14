package com.acme.finance.fpna.planversion.profile;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictPlanVersionReservationAdjuster(double step) implements StrictPlanVersionReservationStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictPlanVersionReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
