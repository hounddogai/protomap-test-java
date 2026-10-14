package com.acme.finance.spendctl.vendorspend.variance;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendSegmentRequiredContactEmailRule(String message) implements VendorSpendSegmentRule {
    @Override
    public List<String> check(VendorSpendSegment item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
