package com.acme.finance.fpna.scenario.recorditem;

/** One step of the scenario reservation calculation. */
public interface ScenarioReservationModifier {
    String describe();

    double adjust(ScenarioReservation item, double value);
}
