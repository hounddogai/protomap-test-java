package com.acme.finance.fpna.scenario.variance;

/** One step of the batched scenario override calculation. */
public interface BatchedScenarioOverrideFactor {
    String describe();

    double adjust(BatchedScenarioOverride item, double value);
}
