package com.acme.finance.revrec.billing.notice;

public record MinimumPrimaryBillingTierAdjuster(double minimum) implements PrimaryBillingTierStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PrimaryBillingTier item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
