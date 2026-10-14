package com.acme.finance.fpna.scenario.forecast;

/** One step of the adaptive scenario schedule calculation. */
public interface AdaptiveScenarioScheduleAdjuster {
    String describe();

    double adjust(AdaptiveScenarioSchedule item, double value);
}
