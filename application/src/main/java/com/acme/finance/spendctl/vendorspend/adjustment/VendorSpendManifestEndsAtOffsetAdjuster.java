package com.acme.finance.spendctl.vendorspend.adjustment;

public record VendorSpendManifestEndsAtOffsetAdjuster(double weight) implements VendorSpendManifestModifier {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(VendorSpendManifest item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
