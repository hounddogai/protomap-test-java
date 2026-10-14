package com.acme.finance.fpna.scenario.audit;

/** One step of the global scenario rollup calculation. */
public interface GlobalScenarioRollupStep {
    String describe();

    double adjust(GlobalScenarioRollup item, double value);
}
