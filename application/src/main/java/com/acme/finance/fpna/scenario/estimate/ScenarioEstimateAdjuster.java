package com.acme.finance.fpna.scenario.estimate;

/** One step of the scenario estimate calculation. */
public interface ScenarioEstimateAdjuster {
    String describe();

    double adjust(ScenarioEstimate item, double value);
}
