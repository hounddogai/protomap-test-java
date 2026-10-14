package com.acme.finance.spendctl.policybreach.overrideitem;

public record CapPolicyBreachRecordAdjuster(double cap) implements PolicyBreachRecordStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PolicyBreachRecord item, double value) {
        return Math.min(value, cap);
    }
}
