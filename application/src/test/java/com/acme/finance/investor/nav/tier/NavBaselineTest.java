package com.acme.finance.investor.nav.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavBaselineTest {
    @Test
    void startsInRequested() {
        NavBaseline item = NavBaselines.newNavBaseline("code-277", "label-903");
        assertEquals(NavBaselineStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        NavBaseline item = NavBaselines.newNavBaseline("code-277", "label-903");
        try {
            item.moveTo(NavBaselineStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NavBaselineStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        NavBaseline item = NavBaselines.newNavBaseline("code-277", "label-903");
        item.setStatus(NavBaselineStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NavBaselineStatus.REQUESTED), "move");
    }
}
