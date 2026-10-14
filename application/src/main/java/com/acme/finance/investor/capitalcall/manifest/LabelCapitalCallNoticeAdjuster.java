package com.acme.finance.investor.capitalcall.manifest;

import java.util.Map;

public record LabelCapitalCallNoticeAdjuster(Map<String, Double> factors) implements CapitalCallNoticeAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(CapitalCallNotice item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
