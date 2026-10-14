package com.acme.finance.spendctl.policybreach.metric;

public record PercentPolicyBreachSummaryAdjuster(double percent) implements PolicyBreachSummaryFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PolicyBreachSummary item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
