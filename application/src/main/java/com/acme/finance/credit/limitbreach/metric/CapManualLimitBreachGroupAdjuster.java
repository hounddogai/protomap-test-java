package com.acme.finance.credit.limitbreach.metric;

public record CapManualLimitBreachGroupAdjuster(double cap) implements ManualLimitBreachGroupStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ManualLimitBreachGroup item, double value) {
        return Math.min(value, cap);
    }
}
