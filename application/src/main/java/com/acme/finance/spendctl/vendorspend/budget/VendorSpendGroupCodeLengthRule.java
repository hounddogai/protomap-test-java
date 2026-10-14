package com.acme.finance.spendctl.vendorspend.budget;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendGroupCodeLengthRule(int maxLength) implements VendorSpendGroupRule {
    @Override
    public List<String> check(VendorSpendGroup item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
