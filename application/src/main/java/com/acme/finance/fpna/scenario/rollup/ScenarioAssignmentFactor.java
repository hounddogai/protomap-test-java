package com.acme.finance.fpna.scenario.rollup;

/** One step of the scenario assignment calculation. */
public interface ScenarioAssignmentFactor {
    String describe();

    double adjust(ScenarioAssignment item, double value);
}
