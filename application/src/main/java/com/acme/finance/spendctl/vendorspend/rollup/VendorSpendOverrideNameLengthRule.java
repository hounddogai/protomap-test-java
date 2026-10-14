package com.acme.finance.spendctl.vendorspend.rollup;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendOverrideNameLengthRule(int maxLength) implements VendorSpendOverrideRule {
    @Override
    public List<String> check(VendorSpendOverride item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
