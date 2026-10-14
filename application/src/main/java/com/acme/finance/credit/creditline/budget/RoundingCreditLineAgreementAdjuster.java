package com.acme.finance.credit.creditline.budget;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCreditLineAgreementAdjuster(double step) implements CreditLineAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CreditLineAgreement item, double value) {
        return Numbers.roundTo(value, step);
    }
}
