package com.acme.finance.spendctl.receipt.batch;

public record PercentDefaultReceiptBundleAdjuster(double percent) implements DefaultReceiptBundleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultReceiptBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
