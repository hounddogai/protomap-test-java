package com.acme.finance.spendctl.vendorspend.adjustment;

import java.util.List;

public record TieredVendorSpendManifestAdjuster(
        List<Double> bounds,
        List<Double> rates) implements VendorSpendManifestModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(VendorSpendManifest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
