package com.acme.finance.spendctl.vendorspend.budget;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendGroupTitleLengthRule(int maxLength) implements VendorSpendGroupRule {
    @Override
    public List<String> check(VendorSpendGroup item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
