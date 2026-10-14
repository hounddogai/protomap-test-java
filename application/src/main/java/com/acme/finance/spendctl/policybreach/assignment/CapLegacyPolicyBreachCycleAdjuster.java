package com.acme.finance.spendctl.policybreach.assignment;

public record CapLegacyPolicyBreachCycleAdjuster(double cap) implements LegacyPolicyBreachCycleStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyPolicyBreachCycle item, double value) {
        return Math.min(value, cap);
    }
}
