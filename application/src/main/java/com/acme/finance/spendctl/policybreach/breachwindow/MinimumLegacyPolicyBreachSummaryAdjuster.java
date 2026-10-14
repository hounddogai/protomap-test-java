package com.acme.finance.spendctl.policybreach.breachwindow;

public record MinimumLegacyPolicyBreachSummaryAdjuster(double minimum) implements LegacyPolicyBreachSummaryFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyPolicyBreachSummary item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
