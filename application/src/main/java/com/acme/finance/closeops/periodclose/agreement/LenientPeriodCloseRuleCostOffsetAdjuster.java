package com.acme.finance.closeops.periodclose.agreement;

public record LenientPeriodCloseRuleCostOffsetAdjuster(double weight) implements LenientPeriodCloseRuleModifier {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(LenientPeriodCloseRule item, double value) {
        return value + item.getCost() * weight;
    }
}
