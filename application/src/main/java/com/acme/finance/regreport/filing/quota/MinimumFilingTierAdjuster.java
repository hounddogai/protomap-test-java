package com.acme.finance.regreport.filing.quota;

public record MinimumFilingTierAdjuster(double minimum) implements FilingTierAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FilingTier item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
