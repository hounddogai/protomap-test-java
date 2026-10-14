package com.acme.finance.spendctl.vendorspend.adjustment;

public record MinimumVendorSpendManifestAdjuster(double minimum) implements VendorSpendManifestModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(VendorSpendManifest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
