package com.acme.finance.revrec.billing.checkpoint;

public record MinimumBillingTierAdjuster(double minimum) implements BillingTierModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BillingTier item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
