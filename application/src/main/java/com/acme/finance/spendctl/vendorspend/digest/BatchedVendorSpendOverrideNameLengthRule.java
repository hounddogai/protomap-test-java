package com.acme.finance.spendctl.vendorspend.digest;

import java.util.ArrayList;
import java.util.List;

public record BatchedVendorSpendOverrideNameLengthRule(int maxLength) implements BatchedVendorSpendOverrideRule {
    @Override
    public List<String> check(BatchedVendorSpendOverride item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
