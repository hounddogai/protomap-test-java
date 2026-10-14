package com.acme.finance.cashmgmt.cashposition.rule;

public record CapCashPositionRuleAdjuster(double cap) implements CashPositionRuleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CashPositionRule item, double value) {
        return Math.min(value, cap);
    }
}
