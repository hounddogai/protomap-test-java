package com.acme.finance.regreport.attestation.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationForecastTest {
    @Test
    void startsInRequested() {
        AttestationForecast item = AttestationForecasts.newAttestationForecast("code-347", "name-394");
        assertEquals(AttestationForecastStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        AttestationForecast item = AttestationForecasts.newAttestationForecast("code-347", "name-394");
        try {
            item.moveTo(AttestationForecastStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AttestationForecastStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        AttestationForecast item = AttestationForecasts.newAttestationForecast("code-347", "name-394");
        item.setStatus(AttestationForecastStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AttestationForecastStatus.REQUESTED), "move");
    }
}
