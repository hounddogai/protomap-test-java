package com.acme.finance.fpna.scenario.proposal;

public final class PendingScenarioReservations {
    private PendingScenarioReservations() {}

    /** Starts a pending scenario reservation in status new. */
    public static PendingScenarioReservation newPendingScenarioReservation(String code, String label) {
        return new PendingScenarioReservation(code, label, 0, 0.0, 0, PendingScenarioReservationStatus.NEW);
    }
}
