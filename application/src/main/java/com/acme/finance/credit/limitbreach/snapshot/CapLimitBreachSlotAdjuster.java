package com.acme.finance.credit.limitbreach.snapshot;

public record CapLimitBreachSlotAdjuster(double cap) implements LimitBreachSlotAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LimitBreachSlot item, double value) {
        return Math.min(value, cap);
    }
}
