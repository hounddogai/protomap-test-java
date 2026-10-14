package com.acme.finance.cashmgmt.cashposition.template;

public record MinimumCashPositionTemplateAdjuster(double minimum) implements CashPositionTemplateModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CashPositionTemplate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
