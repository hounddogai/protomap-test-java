package com.acme.finance.cashmgmt.forecast.plan;

/** One step of the regional forecast milestone calculation. */
public interface RegionalForecastMilestoneModifier {
    String describe();

    double adjust(RegionalForecastMilestone item, double value);
}
