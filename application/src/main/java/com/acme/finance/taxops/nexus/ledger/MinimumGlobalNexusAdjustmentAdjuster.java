package com.acme.finance.taxops.nexus.ledger;

public record MinimumGlobalNexusAdjustmentAdjuster(double minimum) implements GlobalNexusAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalNexusAdjustment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
