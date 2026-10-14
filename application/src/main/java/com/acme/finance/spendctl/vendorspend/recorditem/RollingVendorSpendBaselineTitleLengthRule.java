package com.acme.finance.spendctl.vendorspend.recorditem;

import java.util.ArrayList;
import java.util.List;

public record RollingVendorSpendBaselineTitleLengthRule(int maxLength) implements RollingVendorSpendBaselineRule {
    @Override
    public List<String> check(RollingVendorSpendBaseline item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
