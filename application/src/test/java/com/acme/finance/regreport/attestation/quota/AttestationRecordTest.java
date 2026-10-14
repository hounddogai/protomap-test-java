package com.acme.finance.regreport.attestation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationRecordTest {
    @Test
    void startsInProposed() {
        AttestationRecord item = AttestationRecords.newAttestationRecord("code-431", "name-649");
        assertEquals(AttestationRecordStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        AttestationRecord item = AttestationRecords.newAttestationRecord("code-431", "name-649");
        try {
            item.moveTo(AttestationRecordStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AttestationRecordStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        AttestationRecord item = AttestationRecords.newAttestationRecord("code-431", "name-649");
        item.setStatus(AttestationRecordStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(AttestationRecordStatus.PROPOSED), "move");
    }
}
