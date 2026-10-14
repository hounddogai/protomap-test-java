package com.acme.finance.spendctl.policybreach.breachwindow;

public record CapLegacyPolicyBreachSummaryAdjuster(double cap) implements LegacyPolicyBreachSummaryFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyPolicyBreachSummary item, double value) {
        return Math.min(value, cap);
    }
}
