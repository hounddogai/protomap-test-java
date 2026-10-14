package com.acme.finance.spendctl.receipt.quota;

public record CapReceiptTierAdjuster(double cap) implements ReceiptTierFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ReceiptTier item, double value) {
        return Math.min(value, cap);
    }
}
