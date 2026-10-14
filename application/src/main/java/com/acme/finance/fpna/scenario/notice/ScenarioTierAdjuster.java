package com.acme.finance.fpna.scenario.notice;

/** One step of the scenario tier calculation. */
public interface ScenarioTierAdjuster {
    String describe();

    double adjust(ScenarioTier item, double value);
}
