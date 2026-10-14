package com.acme.finance.taxops.nexus.ledger;

public record CapGlobalNexusAdjustmentAdjuster(double cap) implements GlobalNexusAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalNexusAdjustment item, double value) {
        return Math.min(value, cap);
    }
}
