package com.acme.finance.credit.limitbreach.recorditem;

public record CapLimitBreachRecordAdjuster(double cap) implements LimitBreachRecordFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LimitBreachRecord item, double value) {
        return Math.min(value, cap);
    }
}
