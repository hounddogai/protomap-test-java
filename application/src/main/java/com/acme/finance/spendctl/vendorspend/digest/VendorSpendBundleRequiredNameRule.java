package com.acme.finance.spendctl.vendorspend.digest;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendBundleRequiredNameRule(String message) implements VendorSpendBundleRule {
    @Override
    public List<String> check(VendorSpendBundle item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
