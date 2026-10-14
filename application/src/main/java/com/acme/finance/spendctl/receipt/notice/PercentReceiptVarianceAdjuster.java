package com.acme.finance.spendctl.receipt.notice;

public record PercentReceiptVarianceAdjuster(double percent) implements ReceiptVarianceModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ReceiptVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
