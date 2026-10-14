package com.acme.finance.spendctl.receipt.receiptscore;

public record CapReceiptAssignmentAdjuster(double cap) implements ReceiptAssignmentStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ReceiptAssignment item, double value) {
        return Math.min(value, cap);
    }
}
