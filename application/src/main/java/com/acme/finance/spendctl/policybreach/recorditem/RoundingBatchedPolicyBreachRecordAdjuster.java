package com.acme.finance.spendctl.policybreach.recorditem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedPolicyBreachRecordAdjuster(double step) implements BatchedPolicyBreachRecordFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedPolicyBreachRecord item, double value) {
        return Numbers.roundTo(value, step);
    }
}
