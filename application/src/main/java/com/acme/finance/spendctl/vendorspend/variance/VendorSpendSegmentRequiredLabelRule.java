package com.acme.finance.spendctl.vendorspend.variance;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendSegmentRequiredLabelRule(String message) implements VendorSpendSegmentRule {
    @Override
    public List<String> check(VendorSpendSegment item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
