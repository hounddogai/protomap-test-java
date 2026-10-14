package com.acme.finance.fpna.scenario.claim;

/** One step of the legacy scenario request calculation. */
public interface LegacyScenarioRequestAdjuster {
    String describe();

    double adjust(LegacyScenarioRequest item, double value);
}
