package com.acme.finance.fpna.scenario.template;

/** One step of the scenario schedule calculation. */
public interface ScenarioScheduleFactor {
    String describe();

    double adjust(ScenarioSchedule item, double value);
}
