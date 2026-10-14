package com.acme.finance.regreport.attestation.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingAttestationOverrideTest {
    @Test
    void startsInPlanned() {
        RollingAttestationOverride item = RollingAttestationOverrides.newRollingAttestationOverride("code-843", "name-378");
        assertEquals(RollingAttestationOverrideStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        RollingAttestationOverride item = RollingAttestationOverrides.newRollingAttestationOverride("code-843", "name-378");
        try {
            item.moveTo(RollingAttestationOverrideStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingAttestationOverrideStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        RollingAttestationOverride item = RollingAttestationOverrides.newRollingAttestationOverride("code-843", "name-378");
        item.setStatus(RollingAttestationOverrideStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingAttestationOverrideStatus.PLANNED), "move");
    }
}
