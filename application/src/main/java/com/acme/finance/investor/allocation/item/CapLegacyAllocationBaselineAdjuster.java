package com.acme.finance.investor.allocation.item;

public record CapLegacyAllocationBaselineAdjuster(double cap) implements LegacyAllocationBaselineModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyAllocationBaseline item, double value) {
        return Math.min(value, cap);
    }
}
