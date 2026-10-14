package com.acme.finance.spendctl.policybreach.batch;

public record CapPolicyBreachBatchAdjuster(double cap) implements PolicyBreachBatchModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PolicyBreachBatch item, double value) {
        return Math.min(value, cap);
    }
}
