package com.acme.finance.investor.nav.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavOverrideTest {
    @Test
    void startsInPlanned() {
        NavOverride item = NavOverrides.newNavOverride("code-499", "label-755");
        assertEquals(NavOverrideStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        NavOverride item = NavOverrides.newNavOverride("code-499", "label-755");
        try {
            item.moveTo(NavOverrideStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NavOverrideStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        NavOverride item = NavOverrides.newNavOverride("code-499", "label-755");
        item.setStatus(NavOverrideStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NavOverrideStatus.PLANNED), "move");
    }
}
