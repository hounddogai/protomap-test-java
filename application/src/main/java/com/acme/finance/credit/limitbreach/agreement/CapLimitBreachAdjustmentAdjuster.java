package com.acme.finance.credit.limitbreach.agreement;

public record CapLimitBreachAdjustmentAdjuster(double cap) implements LimitBreachAdjustmentStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LimitBreachAdjustment item, double value) {
        return Math.min(value, cap);
    }
}
