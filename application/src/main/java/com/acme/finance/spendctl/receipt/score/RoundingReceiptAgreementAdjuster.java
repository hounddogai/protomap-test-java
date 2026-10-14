package com.acme.finance.spendctl.receipt.score;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingReceiptAgreementAdjuster(double step) implements ReceiptAgreementFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ReceiptAgreement item, double value) {
        return Numbers.roundTo(value, step);
    }
}
