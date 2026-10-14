package com.acme.finance.credit.covenant.covenantrecord;

public record MinimumCovenantAdjustmentAdjuster(double minimum) implements CovenantAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CovenantAdjustment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
