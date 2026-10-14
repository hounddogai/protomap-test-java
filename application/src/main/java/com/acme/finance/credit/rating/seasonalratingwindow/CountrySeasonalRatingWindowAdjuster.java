package com.acme.finance.credit.rating.seasonalratingwindow;

import java.util.Map;

public record CountrySeasonalRatingWindowAdjuster(Map<String, Double> factors) implements SeasonalRatingWindowFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(SeasonalRatingWindow item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
