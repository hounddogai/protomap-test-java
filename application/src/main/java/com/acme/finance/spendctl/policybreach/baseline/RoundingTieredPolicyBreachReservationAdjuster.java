package com.acme.finance.spendctl.policybreach.baseline;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredPolicyBreachReservationAdjuster(double step) implements TieredPolicyBreachReservationStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredPolicyBreachReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
