package com.acme.finance.regreport.attestation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationNoticeTest {
    @Test
    void startsInProposed() {
        AttestationNotice item = AttestationNotices.newAttestationNotice("code-393", "name-516");
        assertEquals(AttestationNoticeStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        AttestationNotice item = AttestationNotices.newAttestationNotice("code-393", "name-516");
        try {
            item.moveTo(AttestationNoticeStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AttestationNoticeStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        AttestationNotice item = AttestationNotices.newAttestationNotice("code-393", "name-516");
        item.setStatus(AttestationNoticeStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(AttestationNoticeStatus.PROPOSED), "move");
    }
}
