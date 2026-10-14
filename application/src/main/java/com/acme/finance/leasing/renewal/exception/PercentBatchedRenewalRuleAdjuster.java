package com.acme.finance.leasing.renewal.exception;

public record PercentBatchedRenewalRuleAdjuster(double percent) implements BatchedRenewalRuleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedRenewalRule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
