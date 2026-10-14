package com.acme.finance.credit.creditline.slot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingCreditLineAgreementAdjuster(double step) implements PendingCreditLineAgreementFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingCreditLineAgreement item, double value) {
        return Numbers.roundTo(value, step);
    }
}
