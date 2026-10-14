package com.acme.finance.fpna.scenario.recorditem;

public final class ScenarioReservations {
    private ScenarioReservations() {}

    /** Starts a scenario reservation in status idle. */
    public static ScenarioReservation newScenarioReservation(String code, String title) {
        return new ScenarioReservation(code, title, "", 0.0, 0.0, "", 0, ScenarioReservationStatus.IDLE);
    }
}
