package com.acme.finance.credit.covenant.notice;

import java.util.List;

public record TieredSeasonalCovenantNoticeAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SeasonalCovenantNoticeStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SeasonalCovenantNotice item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
