package com.acme.finance.spendctl.policybreach.baseline;

public record CapFallbackPolicyBreachRecordAdjuster(double cap) implements FallbackPolicyBreachRecordAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackPolicyBreachRecord item, double value) {
        return Math.min(value, cap);
    }
}
