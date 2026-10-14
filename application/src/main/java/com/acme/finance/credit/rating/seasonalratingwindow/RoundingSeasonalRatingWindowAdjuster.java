package com.acme.finance.credit.rating.seasonalratingwindow;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalRatingWindowAdjuster(double step) implements SeasonalRatingWindowFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalRatingWindow item, double value) {
        return Numbers.roundTo(value, step);
    }
}
