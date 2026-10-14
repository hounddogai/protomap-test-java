package com.acme.finance.revrec.billing.rule;

public record MinimumBillingRollupAdjuster(double minimum) implements BillingRollupFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BillingRollup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
