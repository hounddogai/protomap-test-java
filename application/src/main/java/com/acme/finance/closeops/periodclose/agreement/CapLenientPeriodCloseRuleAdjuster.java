package com.acme.finance.closeops.periodclose.agreement;

public record CapLenientPeriodCloseRuleAdjuster(double cap) implements LenientPeriodCloseRuleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientPeriodCloseRule item, double value) {
        return Math.min(value, cap);
    }
}
