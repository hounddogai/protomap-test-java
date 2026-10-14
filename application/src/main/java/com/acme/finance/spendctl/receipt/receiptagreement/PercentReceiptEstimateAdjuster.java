package com.acme.finance.spendctl.receipt.receiptagreement;

public record PercentReceiptEstimateAdjuster(double percent) implements ReceiptEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ReceiptEstimate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
