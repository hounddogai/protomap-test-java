package com.acme.finance.leasing.amortization.group;

public record MinimumAmortizationTierAdjuster(double minimum) implements AmortizationTierFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AmortizationTier item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
