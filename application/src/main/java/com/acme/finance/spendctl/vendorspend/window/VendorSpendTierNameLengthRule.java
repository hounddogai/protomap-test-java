package com.acme.finance.spendctl.vendorspend.window;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendTierNameLengthRule(int maxLength) implements VendorSpendTierRule {
    @Override
    public List<String> check(VendorSpendTier item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
