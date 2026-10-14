package com.acme.finance.spendctl.receipt.rule;

public record PercentReceiptManifestAdjuster(double percent) implements ReceiptManifestModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ReceiptManifest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
