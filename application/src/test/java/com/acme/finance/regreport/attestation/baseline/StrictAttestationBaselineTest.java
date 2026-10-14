package com.acme.finance.regreport.attestation.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictAttestationBaselineTest {
    @Test
    void startsInIdle() {
        StrictAttestationBaseline item = StrictAttestationBaselines.newStrictAttestationBaseline("code-95", "label-22");
        assertEquals(StrictAttestationBaselineStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        StrictAttestationBaseline item = StrictAttestationBaselines.newStrictAttestationBaseline("code-95", "label-22");
        try {
            item.moveTo(StrictAttestationBaselineStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictAttestationBaselineStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        StrictAttestationBaseline item = StrictAttestationBaselines.newStrictAttestationBaseline("code-95", "label-22");
        item.setStatus(StrictAttestationBaselineStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictAttestationBaselineStatus.IDLE), "move");
    }
}
