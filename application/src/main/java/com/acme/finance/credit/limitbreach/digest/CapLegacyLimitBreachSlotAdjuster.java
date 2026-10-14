package com.acme.finance.credit.limitbreach.digest;

public record CapLegacyLimitBreachSlotAdjuster(double cap) implements LegacyLimitBreachSlotAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyLimitBreachSlot item, double value) {
        return Math.min(value, cap);
    }
}
