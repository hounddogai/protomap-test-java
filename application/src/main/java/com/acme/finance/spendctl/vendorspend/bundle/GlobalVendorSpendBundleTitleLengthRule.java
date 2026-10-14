package com.acme.finance.spendctl.vendorspend.bundle;

import java.util.ArrayList;
import java.util.List;

public record GlobalVendorSpendBundleTitleLengthRule(int maxLength) implements GlobalVendorSpendBundleRule {
    @Override
    public List<String> check(GlobalVendorSpendBundle item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
