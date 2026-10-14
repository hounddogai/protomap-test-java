package com.acme.finance.credit.limitbreach.metric;

public record CapLimitBreachEntryAdjuster(double cap) implements LimitBreachEntryAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LimitBreachEntry item, double value) {
        return Math.min(value, cap);
    }
}
