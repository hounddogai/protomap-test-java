package com.acme.finance.spendctl.vendorspend.summary;

import java.util.ArrayList;
import java.util.List;

public record CappedVendorSpendSummaryRegionLengthRule(int maxLength) implements CappedVendorSpendSummaryRule {
    @Override
    public List<String> check(CappedVendorSpendSummary item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
