package com.acme.finance.spendctl.policybreach.recorditem;

public record MinimumBatchedPolicyBreachRecordAdjuster(double minimum) implements BatchedPolicyBreachRecordFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedPolicyBreachRecord item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
