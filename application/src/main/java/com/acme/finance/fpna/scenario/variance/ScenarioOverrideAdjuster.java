package com.acme.finance.fpna.scenario.variance;

/** One step of the scenario override calculation. */
public interface ScenarioOverrideAdjuster {
    String describe();

    double adjust(ScenarioOverride item, double value);
}
