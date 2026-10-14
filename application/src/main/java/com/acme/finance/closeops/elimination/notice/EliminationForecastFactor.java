package com.acme.finance.closeops.elimination.notice;

/** One step of the elimination forecast calculation. */
public interface EliminationForecastFactor {
    String describe();

    double adjust(EliminationForecast item, double value);
}
