package com.acme.finance.fpna.driver.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryDriverOverrideTest {
    @Test
    void startsInPlanned() {
        PrimaryDriverOverride item = PrimaryDriverOverrides.newPrimaryDriverOverride("code-961", "label-102");
        assertEquals(PrimaryDriverOverrideStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        PrimaryDriverOverride item = PrimaryDriverOverrides.newPrimaryDriverOverride("code-961", "label-102");
        try {
            item.moveTo(PrimaryDriverOverrideStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryDriverOverrideStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PrimaryDriverOverride item = PrimaryDriverOverrides.newPrimaryDriverOverride("code-961", "label-102");
        item.setStatus(PrimaryDriverOverrideStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryDriverOverrideStatus.PLANNED), "move");
    }
}
