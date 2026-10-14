package com.acme.finance.spendctl.receipt.receiptquota;

public record PercentReceiptRequestAdjuster(double percent) implements ReceiptRequestFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ReceiptRequest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
