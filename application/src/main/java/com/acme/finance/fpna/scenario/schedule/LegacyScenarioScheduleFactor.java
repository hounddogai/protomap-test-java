package com.acme.finance.fpna.scenario.schedule;

/** One step of the legacy scenario schedule calculation. */
public interface LegacyScenarioScheduleFactor {
    String describe();

    double adjust(LegacyScenarioSchedule item, double value);
}
