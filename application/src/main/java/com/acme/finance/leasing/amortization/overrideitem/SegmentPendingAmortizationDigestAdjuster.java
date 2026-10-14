package com.acme.finance.leasing.amortization.overrideitem;

import java.util.Map;

public record SegmentPendingAmortizationDigestAdjuster(
        Map<String, Double> factors) implements PendingAmortizationDigestAdjuster {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(PendingAmortizationDigest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
