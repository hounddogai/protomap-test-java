package com.acme.finance.spendctl.receipt.batch;

public record PercentLenientReceiptVarianceAdjuster(double percent) implements LenientReceiptVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientReceiptVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
