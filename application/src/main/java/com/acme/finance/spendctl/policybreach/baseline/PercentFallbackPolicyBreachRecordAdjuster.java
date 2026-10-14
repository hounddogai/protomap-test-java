package com.acme.finance.spendctl.policybreach.baseline;

public record PercentFallbackPolicyBreachRecordAdjuster(double percent) implements FallbackPolicyBreachRecordAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackPolicyBreachRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
