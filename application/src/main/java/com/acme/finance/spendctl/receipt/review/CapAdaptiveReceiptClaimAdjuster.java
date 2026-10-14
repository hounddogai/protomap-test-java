package com.acme.finance.spendctl.receipt.review;

public record CapAdaptiveReceiptClaimAdjuster(double cap) implements AdaptiveReceiptClaimFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveReceiptClaim item, double value) {
        return Math.min(value, cap);
    }
}
