package com.acme.finance.leasing.rightofuse.usetier;

public record MinimumPrimaryRightOfUseTierAdjuster(double minimum) implements PrimaryRightOfUseTierStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PrimaryRightOfUseTier item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
