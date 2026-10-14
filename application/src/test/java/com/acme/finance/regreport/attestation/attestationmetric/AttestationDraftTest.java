package com.acme.finance.regreport.attestation.attestationmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationDraftTest {
    @Test
    void startsInRequested() {
        AttestationDraft item = AttestationDrafts.newAttestationDraft("code-563", "name-58");
        assertEquals(AttestationDraftStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        AttestationDraft item = AttestationDrafts.newAttestationDraft("code-563", "name-58");
        try {
            item.moveTo(AttestationDraftStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AttestationDraftStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        AttestationDraft item = AttestationDrafts.newAttestationDraft("code-563", "name-58");
        item.setStatus(AttestationDraftStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AttestationDraftStatus.REQUESTED), "move");
    }
}
