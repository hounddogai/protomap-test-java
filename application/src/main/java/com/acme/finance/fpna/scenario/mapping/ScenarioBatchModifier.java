package com.acme.finance.fpna.scenario.mapping;

/** One step of the scenario batch calculation. */
public interface ScenarioBatchModifier {
    String describe();

    double adjust(ScenarioBatch item, double value);
}
