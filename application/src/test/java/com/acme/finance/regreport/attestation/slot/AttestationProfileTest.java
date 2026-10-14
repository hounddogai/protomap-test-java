package com.acme.finance.regreport.attestation.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationProfileTest {
    @Test
    void startsInNew() {
        AttestationProfile item = AttestationProfiles.newAttestationProfile("code-374", "title-490");
        assertEquals(AttestationProfileStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        AttestationProfile item = AttestationProfiles.newAttestationProfile("code-374", "title-490");
        try {
            item.moveTo(AttestationProfileStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AttestationProfileStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        AttestationProfile item = AttestationProfiles.newAttestationProfile("code-374", "title-490");
        item.setStatus(AttestationProfileStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AttestationProfileStatus.NEW), "move");
    }
}
