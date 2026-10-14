package com.acme.finance.leasing.lease.agreement;

import java.util.Map;

public record TitleLeaseDraftAdjuster(Map<String, Double> factors) implements LeaseDraftModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(LeaseDraft item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
