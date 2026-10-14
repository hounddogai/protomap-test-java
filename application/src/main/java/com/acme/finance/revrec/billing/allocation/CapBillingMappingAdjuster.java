package com.acme.finance.revrec.billing.allocation;

public record CapBillingMappingAdjuster(double cap) implements BillingMappingStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BillingMapping item, double value) {
        return Math.min(value, cap);
    }
}
