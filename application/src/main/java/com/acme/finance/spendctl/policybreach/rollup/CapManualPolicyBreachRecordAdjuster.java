package com.acme.finance.spendctl.policybreach.rollup;

public record CapManualPolicyBreachRecordAdjuster(double cap) implements ManualPolicyBreachRecordModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ManualPolicyBreachRecord item, double value) {
        return Math.min(value, cap);
    }
}
