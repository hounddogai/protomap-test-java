package com.acme.finance.spendctl.receipt.allocation;

public record PercentReceiptClaimAdjuster(double percent) implements ReceiptClaimFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ReceiptClaim item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
