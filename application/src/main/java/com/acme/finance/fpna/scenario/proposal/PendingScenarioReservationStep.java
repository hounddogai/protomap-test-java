package com.acme.finance.fpna.scenario.proposal;

/** One step of the pending scenario reservation calculation. */
public interface PendingScenarioReservationStep {
    String describe();

    double adjust(PendingScenarioReservation item, double value);
}
