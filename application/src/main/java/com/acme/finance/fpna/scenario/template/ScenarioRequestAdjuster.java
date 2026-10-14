package com.acme.finance.fpna.scenario.template;

/** One step of the scenario request calculation. */
public interface ScenarioRequestAdjuster {
    String describe();

    double adjust(ScenarioRequest item, double value);
}
