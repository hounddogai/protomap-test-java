package com.acme.finance.spendctl.vendorspend.digest;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendBundleAmountRangeRule(double min, double max) implements VendorSpendBundleRule {
    @Override
    public List<String> check(VendorSpendBundle item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
