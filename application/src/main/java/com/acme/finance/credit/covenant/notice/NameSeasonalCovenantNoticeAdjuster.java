package com.acme.finance.credit.covenant.notice;

import java.util.Map;

public record NameSeasonalCovenantNoticeAdjuster(Map<String, Double> factors) implements SeasonalCovenantNoticeStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(SeasonalCovenantNotice item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
