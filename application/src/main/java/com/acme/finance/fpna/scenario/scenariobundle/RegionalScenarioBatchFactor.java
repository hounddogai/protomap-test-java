package com.acme.finance.fpna.scenario.scenariobundle;

/** One step of the regional scenario batch calculation. */
public interface RegionalScenarioBatchFactor {
    String describe();

    double adjust(RegionalScenarioBatch item, double value);
}
