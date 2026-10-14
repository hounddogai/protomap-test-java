package com.acme.finance.taxops.filing.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingTargetTest {
    @Test
    void startsInRequested() {
        FilingTarget item = FilingTargets.newFilingTarget("code-372", "name-332");
        assertEquals(FilingTargetStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        FilingTarget item = FilingTargets.newFilingTarget("code-372", "name-332");
        try {
            item.moveTo(FilingTargetStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingTargetStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        FilingTarget item = FilingTargets.newFilingTarget("code-372", "name-332");
        item.setStatus(FilingTargetStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingTargetStatus.REQUESTED), "move");
    }
}
