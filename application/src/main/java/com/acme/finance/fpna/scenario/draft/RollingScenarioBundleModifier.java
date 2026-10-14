package com.acme.finance.fpna.scenario.draft;

/** One step of the rolling scenario bundle calculation. */
public interface RollingScenarioBundleModifier {
    String describe();

    double adjust(RollingScenarioBundle item, double value);
}
