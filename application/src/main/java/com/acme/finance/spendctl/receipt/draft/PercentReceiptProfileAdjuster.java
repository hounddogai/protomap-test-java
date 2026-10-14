package com.acme.finance.spendctl.receipt.draft;

public record PercentReceiptProfileAdjuster(double percent) implements ReceiptProfileFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ReceiptProfile item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
