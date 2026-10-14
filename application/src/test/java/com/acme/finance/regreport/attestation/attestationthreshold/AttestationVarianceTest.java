package com.acme.finance.regreport.attestation.attestationthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationVarianceTest {
    @Test
    void startsInDraft() {
        AttestationVariance item = AttestationVariances.newAttestationVariance("code-388", "name-224");
        assertEquals(AttestationVarianceStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        AttestationVariance item = AttestationVariances.newAttestationVariance("code-388", "name-224");
        try {
            item.moveTo(AttestationVarianceStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AttestationVarianceStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        AttestationVariance item = AttestationVariances.newAttestationVariance("code-388", "name-224");
        item.setStatus(AttestationVarianceStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AttestationVarianceStatus.DRAFT), "move");
    }
}
