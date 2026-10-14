package com.acme.finance.investor.allocation.snapshot;

public record CapStrictAllocationRuleAdjuster(double cap) implements StrictAllocationRuleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictAllocationRule item, double value) {
        return Math.min(value, cap);
    }
}
