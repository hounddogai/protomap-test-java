package com.acme.finance.credit.covenant.recorditem;

import java.util.Map;

public record TitleLegacyCovenantRecordAdjuster(Map<String, Double> factors) implements LegacyCovenantRecordAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(LegacyCovenantRecord item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
