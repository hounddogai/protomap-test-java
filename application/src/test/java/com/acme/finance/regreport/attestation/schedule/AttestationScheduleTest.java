package com.acme.finance.regreport.attestation.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationScheduleTest {
    @Test
    void startsInNew() {
        AttestationSchedule item = AttestationSchedules.newAttestationSchedule("code-891", "label-429");
        assertEquals(AttestationScheduleStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        AttestationSchedule item = AttestationSchedules.newAttestationSchedule("code-891", "label-429");
        try {
            item.moveTo(AttestationScheduleStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AttestationScheduleStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        AttestationSchedule item = AttestationSchedules.newAttestationSchedule("code-891", "label-429");
        item.setStatus(AttestationScheduleStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AttestationScheduleStatus.NEW), "move");
    }
}
