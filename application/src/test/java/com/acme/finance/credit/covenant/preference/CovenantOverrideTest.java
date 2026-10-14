package com.acme.finance.credit.covenant.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantOverrideTest {
    @Test
    void startsInRequested() {
        CovenantOverride item = CovenantOverrides.newCovenantOverride("code-771", "label-392");
        assertEquals(CovenantOverrideStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        CovenantOverride item = CovenantOverrides.newCovenantOverride("code-771", "label-392");
        try {
            item.moveTo(CovenantOverrideStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CovenantOverrideStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        CovenantOverride item = CovenantOverrides.newCovenantOverride("code-771", "label-392");
        item.setStatus(CovenantOverrideStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CovenantOverrideStatus.REQUESTED), "move");
    }
}
