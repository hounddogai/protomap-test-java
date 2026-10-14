package com.acme.finance.cashmgmt.forecast.plan;

/** One step of the forecast plan calculation. */
public interface ForecastPlanFactor {
    String describe();

    double adjust(ForecastPlan item, double value);
}
