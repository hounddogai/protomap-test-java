package com.acme.finance.spendctl.receipt.rule;

public record CapReceiptManifestAdjuster(double cap) implements ReceiptManifestModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ReceiptManifest item, double value) {
        return Math.min(value, cap);
    }
}
