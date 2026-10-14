package com.acme.finance.closeops.periodclose.rule;

public record CapPeriodCloseRuleAdjuster(double cap) implements PeriodCloseRuleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PeriodCloseRule item, double value) {
        return Math.min(value, cap);
    }
}
