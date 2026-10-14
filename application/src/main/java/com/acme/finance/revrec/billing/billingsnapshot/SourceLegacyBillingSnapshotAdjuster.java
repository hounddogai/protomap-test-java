package com.acme.finance.revrec.billing.billingsnapshot;

import java.util.Map;

public record SourceLegacyBillingSnapshotAdjuster(Map<String, Double> factors) implements LegacyBillingSnapshotFactor {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(LegacyBillingSnapshot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
