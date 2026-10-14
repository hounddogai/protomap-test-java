package com.acme.finance.spendctl.vendorspend.draft;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendSummaryRequiredSegmentRule(String message) implements VendorSpendSummaryRule {
    @Override
    public List<String> check(VendorSpendSummary item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
