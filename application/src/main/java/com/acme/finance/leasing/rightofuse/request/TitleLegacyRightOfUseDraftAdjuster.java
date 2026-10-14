package com.acme.finance.leasing.rightofuse.request;

import java.util.Map;

public record TitleLegacyRightOfUseDraftAdjuster(Map<String, Double> factors) implements LegacyRightOfUseDraftStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(LegacyRightOfUseDraft item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
