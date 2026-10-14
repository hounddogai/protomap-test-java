package com.acme.finance.regreport.attestation.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalAttestationTargetTest {
    @Test
    void startsInRequested() {
        GlobalAttestationTarget item = GlobalAttestationTargets.newGlobalAttestationTarget("code-172", "name-738");
        assertEquals(GlobalAttestationTargetStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        GlobalAttestationTarget item = GlobalAttestationTargets.newGlobalAttestationTarget("code-172", "name-738");
        try {
            item.moveTo(GlobalAttestationTargetStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalAttestationTargetStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        GlobalAttestationTarget item = GlobalAttestationTargets.newGlobalAttestationTarget("code-172", "name-738");
        item.setStatus(GlobalAttestationTargetStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalAttestationTargetStatus.REQUESTED), "move");
    }
}
