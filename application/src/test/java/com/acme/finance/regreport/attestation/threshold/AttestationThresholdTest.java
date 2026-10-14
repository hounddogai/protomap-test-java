package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationThresholdTest {
    @Test
    void startsInOpen() {
        AttestationThreshold item = AttestationThresholds.newAttestationThreshold("code-415", "title-114");
        assertEquals(AttestationThresholdStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        AttestationThreshold item = AttestationThresholds.newAttestationThreshold("code-415", "title-114");
        try {
            item.moveTo(AttestationThresholdStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AttestationThresholdStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        AttestationThreshold item = AttestationThresholds.newAttestationThreshold("code-415", "title-114");
        item.setStatus(AttestationThresholdStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AttestationThresholdStatus.OPEN), "move");
    }
}
