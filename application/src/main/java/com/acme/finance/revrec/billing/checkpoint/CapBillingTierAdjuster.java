package com.acme.finance.revrec.billing.checkpoint;

public record CapBillingTierAdjuster(double cap) implements BillingTierModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BillingTier item, double value) {
        return Math.min(value, cap);
    }
}
