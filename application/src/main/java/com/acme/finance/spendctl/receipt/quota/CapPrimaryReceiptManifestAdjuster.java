package com.acme.finance.spendctl.receipt.quota;

public record CapPrimaryReceiptManifestAdjuster(double cap) implements PrimaryReceiptManifestStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryReceiptManifest item, double value) {
        return Math.min(value, cap);
    }
}
