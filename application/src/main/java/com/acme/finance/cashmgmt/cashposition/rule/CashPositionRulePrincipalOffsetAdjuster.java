package com.acme.finance.cashmgmt.cashposition.rule;

public record CashPositionRulePrincipalOffsetAdjuster(double weight) implements CashPositionRuleModifier {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(CashPositionRule item, double value) {
        return value + item.getPrincipal() * weight;
    }
}
