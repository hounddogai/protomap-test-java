package com.acme.finance.closeops.periodclose.agreement;

public record PercentLenientPeriodCloseRuleAdjuster(double percent) implements LenientPeriodCloseRuleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientPeriodCloseRule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
