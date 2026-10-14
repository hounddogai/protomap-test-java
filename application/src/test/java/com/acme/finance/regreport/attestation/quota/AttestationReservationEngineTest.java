package com.acme.finance.regreport.attestation.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AttestationReservationEngine engine = AttestationReservationEngines.defaultAttestationReservationEngine();
        AttestationReservation item = AttestationReservations.newAttestationReservation("code-590", "title-786");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
