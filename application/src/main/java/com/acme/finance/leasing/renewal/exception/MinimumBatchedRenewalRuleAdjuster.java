package com.acme.finance.leasing.renewal.exception;

public record MinimumBatchedRenewalRuleAdjuster(double minimum) implements BatchedRenewalRuleModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedRenewalRule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
