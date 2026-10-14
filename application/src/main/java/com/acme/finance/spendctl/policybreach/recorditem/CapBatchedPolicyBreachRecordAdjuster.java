package com.acme.finance.spendctl.policybreach.recorditem;

public record CapBatchedPolicyBreachRecordAdjuster(double cap) implements BatchedPolicyBreachRecordFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedPolicyBreachRecord item, double value) {
        return Math.min(value, cap);
    }
}
