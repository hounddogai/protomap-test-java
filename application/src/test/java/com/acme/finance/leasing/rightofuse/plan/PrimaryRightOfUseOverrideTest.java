package com.acme.finance.leasing.rightofuse.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryRightOfUseOverrideTest {
    @Test
    void startsInRequested() {
        PrimaryRightOfUseOverride item = PrimaryRightOfUseOverrides.newPrimaryRightOfUseOverride("code-144", "title-872");
        assertEquals(PrimaryRightOfUseOverrideStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        PrimaryRightOfUseOverride item = PrimaryRightOfUseOverrides.newPrimaryRightOfUseOverride("code-144", "title-872");
        try {
            item.moveTo(PrimaryRightOfUseOverrideStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryRightOfUseOverrideStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PrimaryRightOfUseOverride item = PrimaryRightOfUseOverrides.newPrimaryRightOfUseOverride("code-144", "title-872");
        item.setStatus(PrimaryRightOfUseOverrideStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryRightOfUseOverrideStatus.REQUESTED), "move");
    }
}
