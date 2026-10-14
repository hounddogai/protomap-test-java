package com.acme.finance.regreport.filing.profile;

public record MinimumManualFilingTierAdjuster(double minimum) implements ManualFilingTierAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualFilingTier item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
