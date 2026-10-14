package com.acme.finance.fpna.scenario.allocation;

/** One step of the scenario target calculation. */
public interface ScenarioTargetAdjuster {
    String describe();

    double adjust(ScenarioTarget item, double value);
}
