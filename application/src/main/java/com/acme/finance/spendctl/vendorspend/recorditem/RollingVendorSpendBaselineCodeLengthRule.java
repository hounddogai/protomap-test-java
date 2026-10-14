package com.acme.finance.spendctl.vendorspend.recorditem;

import java.util.ArrayList;
import java.util.List;

public record RollingVendorSpendBaselineCodeLengthRule(int maxLength) implements RollingVendorSpendBaselineRule {
    @Override
    public List<String> check(RollingVendorSpendBaseline item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
