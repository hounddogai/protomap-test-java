package com.acme.finance.spendctl.vendorspend.bundle;

import java.util.ArrayList;
import java.util.List;

public record GlobalVendorSpendBundleFxRateRangeRule(double min, double max) implements GlobalVendorSpendBundleRule {
    @Override
    public List<String> check(GlobalVendorSpendBundle item) {
        double value = item.getFxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("fx rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
