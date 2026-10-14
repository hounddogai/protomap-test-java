package com.acme.finance.regreport.attestation.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationPreferenceTest {
    @Test
    void startsInProposed() {
        AttestationPreference item = AttestationPreferences.newAttestationPreference("code-4", "label-128");
        assertEquals(AttestationPreferenceStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        AttestationPreference item = AttestationPreferences.newAttestationPreference("code-4", "label-128");
        try {
            item.moveTo(AttestationPreferenceStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AttestationPreferenceStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        AttestationPreference item = AttestationPreferences.newAttestationPreference("code-4", "label-128");
        item.setStatus(AttestationPreferenceStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(AttestationPreferenceStatus.PROPOSED), "move");
    }
}
