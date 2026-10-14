package com.acme.finance.revrec.billing.window;

public record CapBillingWindowAdjuster(double cap) implements BillingWindowStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BillingWindow item, double value) {
        return Math.min(value, cap);
    }
}
