package com.acme.finance.cashmgmt.cashposition.rule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCashPositionRuleAdjuster(double step) implements CashPositionRuleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CashPositionRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
