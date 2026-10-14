package com.acme.finance.spendctl.policybreach.baseline;

public record MinimumTieredPolicyBreachReservationAdjuster(
        double minimum) implements TieredPolicyBreachReservationStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TieredPolicyBreachReservation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
