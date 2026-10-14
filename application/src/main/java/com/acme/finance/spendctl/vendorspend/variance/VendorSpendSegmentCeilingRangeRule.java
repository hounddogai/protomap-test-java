package com.acme.finance.spendctl.vendorspend.variance;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendSegmentCeilingRangeRule(double min, double max) implements VendorSpendSegmentRule {
    @Override
    public List<String> check(VendorSpendSegment item) {
        double value = item.getCeiling();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ceiling %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
