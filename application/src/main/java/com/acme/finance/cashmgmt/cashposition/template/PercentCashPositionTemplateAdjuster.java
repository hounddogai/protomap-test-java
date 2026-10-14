package com.acme.finance.cashmgmt.cashposition.template;

public record PercentCashPositionTemplateAdjuster(double percent) implements CashPositionTemplateModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CashPositionTemplate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
