package com.acme.finance.investor.nav.proposal;

import java.util.Map;

public record LabelNavRecordAdjuster(Map<String, Double> factors) implements NavRecordAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(NavRecord item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
