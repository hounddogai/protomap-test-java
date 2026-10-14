package com.acme.finance.revrec.billing.cycle;

public record CapBillingCycleAdjuster(double cap) implements BillingCycleStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BillingCycle item, double value) {
        return Math.min(value, cap);
    }
}
