package com.acme.finance.regreport.attestation.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyAttestationPreferenceTest {
    @Test
    void startsInNew() {
        LegacyAttestationPreference item = LegacyAttestationPreferences.newLegacyAttestationPreference("code-823", "label-221");
        assertEquals(LegacyAttestationPreferenceStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        LegacyAttestationPreference item = LegacyAttestationPreferences.newLegacyAttestationPreference("code-823", "label-221");
        try {
            item.moveTo(LegacyAttestationPreferenceStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyAttestationPreferenceStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LegacyAttestationPreference item = LegacyAttestationPreferences.newLegacyAttestationPreference("code-823", "label-221");
        item.setStatus(LegacyAttestationPreferenceStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyAttestationPreferenceStatus.NEW), "move");
    }
}
