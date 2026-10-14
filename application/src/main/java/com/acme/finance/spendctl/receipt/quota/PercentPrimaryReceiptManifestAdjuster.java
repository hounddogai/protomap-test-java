package com.acme.finance.spendctl.receipt.quota;

public record PercentPrimaryReceiptManifestAdjuster(double percent) implements PrimaryReceiptManifestStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryReceiptManifest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
