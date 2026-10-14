package com.acme.finance.taxops.taxreturn.metric;

import java.util.Map;

public record SegmentTaxReturnDigestAdjuster(Map<String, Double> factors) implements TaxReturnDigestFactor {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(TaxReturnDigest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
