package com.acme.finance.fpna.scenario.audit;

/** One step of the scenario snapshot calculation. */
public interface ScenarioSnapshotStep {
    String describe();

    double adjust(ScenarioSnapshot item, double value);
}
