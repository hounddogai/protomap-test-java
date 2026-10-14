package com.acme.finance.leasing.renewal.exception;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedRenewalRuleAdjuster(double step) implements BatchedRenewalRuleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedRenewalRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
