package com.acme.finance.fpna.scenario.slot;

/** One step of the weighted scenario plan calculation. */
public interface WeightedScenarioPlanAdjuster {
    String describe();

    double adjust(WeightedScenarioPlan item, double value);
}
