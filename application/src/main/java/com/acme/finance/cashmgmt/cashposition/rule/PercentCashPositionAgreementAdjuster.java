package com.acme.finance.cashmgmt.cashposition.rule;

public record PercentCashPositionAgreementAdjuster(double percent) implements CashPositionAgreementModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CashPositionAgreement item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
