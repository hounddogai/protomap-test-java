package com.acme.finance.cashmgmt.sweep.policy;

public record CapPrimarySweepRuleAdjuster(double cap) implements PrimarySweepRuleFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimarySweepRule item, double value) {
        return Math.min(value, cap);
    }
}
