package com.acme.finance.investor.nav.budget;

import java.util.List;

public record TieredNavNoticeAdjuster(List<Double> bounds, List<Double> rates) implements NavNoticeFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(NavNotice item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
