package com.acme.finance.closeops.periodclose.rule;

public record PercentPeriodCloseRuleAdjuster(double percent) implements PeriodCloseRuleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PeriodCloseRule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
