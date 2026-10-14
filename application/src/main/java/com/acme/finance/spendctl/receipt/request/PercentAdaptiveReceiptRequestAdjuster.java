package com.acme.finance.spendctl.receipt.request;

public record PercentAdaptiveReceiptRequestAdjuster(double percent) implements AdaptiveReceiptRequestStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptiveReceiptRequest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
