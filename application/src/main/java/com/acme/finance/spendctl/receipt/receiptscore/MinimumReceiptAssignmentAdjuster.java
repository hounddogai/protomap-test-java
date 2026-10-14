package com.acme.finance.spendctl.receipt.receiptscore;

public record MinimumReceiptAssignmentAdjuster(double minimum) implements ReceiptAssignmentStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ReceiptAssignment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
