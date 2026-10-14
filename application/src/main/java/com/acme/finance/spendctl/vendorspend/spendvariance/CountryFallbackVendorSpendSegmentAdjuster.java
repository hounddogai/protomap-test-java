package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.Map;

public record CountryFallbackVendorSpendSegmentAdjuster(
        Map<String, Double> factors) implements FallbackVendorSpendSegmentFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(FallbackVendorSpendSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
