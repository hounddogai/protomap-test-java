package com.acme.finance.closeops.accrual.digest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAccrualAgreementAdjuster(double step) implements AccrualAgreementStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AccrualAgreement item, double value) {
        return Numbers.roundTo(value, step);
    }
}
