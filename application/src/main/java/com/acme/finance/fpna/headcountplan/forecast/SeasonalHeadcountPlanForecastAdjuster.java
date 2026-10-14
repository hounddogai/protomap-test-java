package com.acme.finance.fpna.headcountplan.forecast;

/** One step of the seasonal headcount plan forecast calculation. */
public interface SeasonalHeadcountPlanForecastAdjuster {
    String describe();

    double adjust(SeasonalHeadcountPlanForecast item, double value);
}
