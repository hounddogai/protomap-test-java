package com.acme.finance.credit.rating.seasonalratingwindow;

import java.util.List;

public record TieredSeasonalRatingWindowAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SeasonalRatingWindowFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SeasonalRatingWindow item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
