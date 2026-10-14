package com.acme.finance.spendctl.vendorspend.adjustment;

public record PercentVendorSpendManifestAdjuster(double percent) implements VendorSpendManifestModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(VendorSpendManifest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
