package com.acme.finance.fpna.scenario.ledger;

/** One step of the manual scenario schedule calculation. */
public interface ManualScenarioScheduleFactor {
    String describe();

    double adjust(ManualScenarioSchedule item, double value);
}
