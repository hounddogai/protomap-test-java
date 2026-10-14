package com.acme.finance.spendctl.policybreach.breachwindow;

public record PercentLegacyPolicyBreachSummaryAdjuster(double percent) implements LegacyPolicyBreachSummaryFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyPolicyBreachSummary item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
