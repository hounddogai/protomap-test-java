package com.acme.finance.fpna.scenario.claim;

/** One step of the default scenario window calculation. */
public interface DefaultScenarioWindowAdjuster {
    String describe();

    double adjust(DefaultScenarioWindow item, double value);
}
