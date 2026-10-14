package com.acme.finance.fpna.scenario.mapping;

/** One step of the scenario window calculation. */
public interface ScenarioWindowModifier {
    String describe();

    double adjust(ScenarioWindow item, double value);
}
