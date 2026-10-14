package com.acme.finance.fpna.scenario.allocation;

/** One step of the scenario allocation calculation. */
public interface ScenarioAllocationModifier {
    String describe();

    double adjust(ScenarioAllocation item, double value);
}
