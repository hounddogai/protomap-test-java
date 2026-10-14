package com.acme.finance.investor.capitalcall.template;

public record MinimumWeightedCapitalCallTierAdjuster(double minimum) implements WeightedCapitalCallTierModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedCapitalCallTier item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
