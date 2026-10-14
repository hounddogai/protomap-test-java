package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationBaselineTest {
    @Test
    void startsInCreated() {
        AttestationBaseline item = AttestationBaselines.newAttestationBaseline("code-230", "name-705");
        assertEquals(AttestationBaselineStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        AttestationBaseline item = AttestationBaselines.newAttestationBaseline("code-230", "name-705");
        try {
            item.moveTo(AttestationBaselineStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AttestationBaselineStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AttestationBaseline item = AttestationBaselines.newAttestationBaseline("code-230", "name-705");
        item.setStatus(AttestationBaselineStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AttestationBaselineStatus.CREATED), "move");
    }
}
