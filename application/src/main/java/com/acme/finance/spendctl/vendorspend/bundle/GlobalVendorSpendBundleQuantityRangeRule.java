package com.acme.finance.spendctl.vendorspend.bundle;

import java.util.ArrayList;
import java.util.List;

public record GlobalVendorSpendBundleQuantityRangeRule(int min, int max) implements GlobalVendorSpendBundleRule {
    @Override
    public List<String> check(GlobalVendorSpendBundle item) {
        int value = item.getQuantity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("quantity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("quantity %s is above %s", value, max));
        }
        return problems;
    }
}
