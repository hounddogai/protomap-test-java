package com.acme.finance.investor.nav.budget;

import java.util.Map;

public record LabelNavNoticeAdjuster(Map<String, Double> factors) implements NavNoticeFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(NavNotice item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
