package com.acme.finance.fpna.scenario.variance;

/** One step of the seasonal scenario snapshot calculation. */
public interface SeasonalScenarioSnapshotModifier {
    String describe();

    double adjust(SeasonalScenarioSnapshot item, double value);
}
