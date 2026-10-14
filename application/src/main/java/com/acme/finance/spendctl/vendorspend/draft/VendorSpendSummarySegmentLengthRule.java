package com.acme.finance.spendctl.vendorspend.draft;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendSummarySegmentLengthRule(int maxLength) implements VendorSpendSummaryRule {
    @Override
    public List<String> check(VendorSpendSummary item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
