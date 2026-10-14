package com.acme.finance.spendctl.vendorspend.spendmilestone;

import java.util.ArrayList;
import java.util.List;

public record DefaultVendorSpendGroupSegmentLengthRule(int maxLength) implements DefaultVendorSpendGroupRule {
    @Override
    public List<String> check(DefaultVendorSpendGroup item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
