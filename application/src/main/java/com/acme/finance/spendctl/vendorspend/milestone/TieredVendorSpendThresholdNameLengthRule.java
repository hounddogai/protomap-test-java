package com.acme.finance.spendctl.vendorspend.milestone;

import java.util.ArrayList;
import java.util.List;

public record TieredVendorSpendThresholdNameLengthRule(int maxLength) implements TieredVendorSpendThresholdRule {
    @Override
    public List<String> check(TieredVendorSpendThreshold item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
