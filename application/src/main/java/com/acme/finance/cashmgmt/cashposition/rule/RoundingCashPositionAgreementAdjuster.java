package com.acme.finance.cashmgmt.cashposition.rule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCashPositionAgreementAdjuster(double step) implements CashPositionAgreementModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CashPositionAgreement item, double value) {
        return Numbers.roundTo(value, step);
    }
}
