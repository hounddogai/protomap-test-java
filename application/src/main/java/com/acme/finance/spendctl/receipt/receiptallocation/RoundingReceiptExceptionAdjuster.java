package com.acme.finance.spendctl.receipt.receiptallocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingReceiptExceptionAdjuster(double step) implements ReceiptExceptionModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ReceiptException item, double value) {
        return Numbers.roundTo(value, step);
    }
}
