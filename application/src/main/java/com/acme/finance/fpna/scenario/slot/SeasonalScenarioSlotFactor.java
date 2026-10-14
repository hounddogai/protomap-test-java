package com.acme.finance.fpna.scenario.slot;

/** One step of the seasonal scenario slot calculation. */
public interface SeasonalScenarioSlotFactor {
    String describe();

    double adjust(SeasonalScenarioSlot item, double value);
}
