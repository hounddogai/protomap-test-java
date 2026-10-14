package com.acme.finance.credit.rating.seasonalratingwindow;

/** One step of the seasonal rating window calculation. */
public interface SeasonalRatingWindowFactor {
    String describe();

    double adjust(SeasonalRatingWindow item, double value);
}
