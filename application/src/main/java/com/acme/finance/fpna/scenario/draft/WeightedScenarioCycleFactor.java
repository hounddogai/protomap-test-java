package com.acme.finance.fpna.scenario.draft;

/** One step of the weighted scenario cycle calculation. */
public interface WeightedScenarioCycleFactor {
    String describe();

    double adjust(WeightedScenarioCycle item, double value);
}
