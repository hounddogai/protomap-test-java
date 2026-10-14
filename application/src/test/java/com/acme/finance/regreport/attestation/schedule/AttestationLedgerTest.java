package com.acme.finance.regreport.attestation.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationLedgerTest {
    @Test
    void startsInOpen() {
        AttestationLedger item = AttestationLedgers.newAttestationLedger("code-810", "name-160");
        assertEquals(AttestationLedgerStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        AttestationLedger item = AttestationLedgers.newAttestationLedger("code-810", "name-160");
        try {
            item.moveTo(AttestationLedgerStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AttestationLedgerStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        AttestationLedger item = AttestationLedgers.newAttestationLedger("code-810", "name-160");
        item.setStatus(AttestationLedgerStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AttestationLedgerStatus.OPEN), "move");
    }
}
