package com.acme.finance.regreport.attestation.attestationmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveAttestationDigestTest {
    @Test
    void startsInPlanned() {
        AdaptiveAttestationDigest item = AdaptiveAttestationDigests.newAdaptiveAttestationDigest("code-434", "title-165");
        assertEquals(AdaptiveAttestationDigestStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        AdaptiveAttestationDigest item = AdaptiveAttestationDigests.newAdaptiveAttestationDigest("code-434", "title-165");
        try {
            item.moveTo(AdaptiveAttestationDigestStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveAttestationDigestStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        AdaptiveAttestationDigest item = AdaptiveAttestationDigests.newAdaptiveAttestationDigest("code-434", "title-165");
        item.setStatus(AdaptiveAttestationDigestStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveAttestationDigestStatus.PLANNED), "move");
    }
}
