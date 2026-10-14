package com.acme.finance.fpna.scenario.claim;

/** One step of the scenario claim calculation. */
public interface ScenarioClaimModifier {
    String describe();

    double adjust(ScenarioClaim item, double value);
}
