package com.acme.finance.spendctl.receipt.review;

public record PercentAdaptiveReceiptClaimAdjuster(double percent) implements AdaptiveReceiptClaimFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptiveReceiptClaim item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
