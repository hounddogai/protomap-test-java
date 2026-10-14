package com.acme.finance.fpna.scenario.slot;

/** One step of the scenario cycle calculation. */
public interface ScenarioCycleFactor {
    String describe();

    double adjust(ScenarioCycle item, double value);
}
