package com.acme.finance.cashmgmt.sweep.policy;

public record CapPrimarySweepPolicyAdjuster(double cap) implements PrimarySweepPolicyStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimarySweepPolicy item, double value) {
        return Math.min(value, cap);
    }
}
