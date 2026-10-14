package com.acme.finance.regreport.attestation.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationRequestTest {
    @Test
    void startsInProposed() {
        AttestationRequest item = AttestationRequests.newAttestationRequest("code-320", "title-861");
        assertEquals(AttestationRequestStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        AttestationRequest item = AttestationRequests.newAttestationRequest("code-320", "title-861");
        try {
            item.moveTo(AttestationRequestStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AttestationRequestStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        AttestationRequest item = AttestationRequests.newAttestationRequest("code-320", "title-861");
        item.setStatus(AttestationRequestStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(AttestationRequestStatus.PROPOSED), "move");
    }
}
