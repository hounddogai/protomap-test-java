package com.acme.finance.spendctl.vendorspend.recorditem;

import java.util.ArrayList;
import java.util.List;

public record RollingVendorSpendBaselineRequiredTitleRule(String message) implements RollingVendorSpendBaselineRule {
    @Override
    public List<String> check(RollingVendorSpendBaseline item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
