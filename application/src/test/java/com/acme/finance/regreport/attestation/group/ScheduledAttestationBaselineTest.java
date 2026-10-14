package com.acme.finance.regreport.attestation.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledAttestationBaselineTest {
    @Test
    void startsInRequested() {
        ScheduledAttestationBaseline item = ScheduledAttestationBaselines.newScheduledAttestationBaseline("code-981", "label-437");
        assertEquals(ScheduledAttestationBaselineStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        ScheduledAttestationBaseline item = ScheduledAttestationBaselines.newScheduledAttestationBaseline("code-981", "label-437");
        try {
            item.moveTo(ScheduledAttestationBaselineStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledAttestationBaselineStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ScheduledAttestationBaseline item = ScheduledAttestationBaselines.newScheduledAttestationBaseline("code-981", "label-437");
        item.setStatus(ScheduledAttestationBaselineStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledAttestationBaselineStatus.REQUESTED), "move");
    }
}
