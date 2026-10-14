package com.acme.finance.spendctl.receipt.receiptscore;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingReceiptAssignmentAdjuster(double step) implements ReceiptAssignmentStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ReceiptAssignment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
