package com.acme.finance.revrec.billing.checkpoint;

public record PercentBillingTierAdjuster(double percent) implements BillingTierModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BillingTier item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
