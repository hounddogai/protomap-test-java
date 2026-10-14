package com.acme.finance.spendctl.receipt.receiptallocation;

public record PercentReceiptExceptionAdjuster(double percent) implements ReceiptExceptionModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ReceiptException item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
