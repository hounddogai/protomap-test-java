package com.acme.finance.closeops.periodclose.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPeriodCloseAgreementAdjuster(double step) implements PeriodCloseAgreementStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PeriodCloseAgreement item, double value) {
        return Numbers.roundTo(value, step);
    }
}
