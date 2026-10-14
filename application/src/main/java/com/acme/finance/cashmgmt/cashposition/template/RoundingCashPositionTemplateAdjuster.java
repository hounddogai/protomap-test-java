package com.acme.finance.cashmgmt.cashposition.template;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCashPositionTemplateAdjuster(double step) implements CashPositionTemplateModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CashPositionTemplate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
