package com.acme.finance.spendctl.policybreach.batch;

public record PercentPolicyBreachBatchAdjuster(double percent) implements PolicyBreachBatchModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PolicyBreachBatch item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
