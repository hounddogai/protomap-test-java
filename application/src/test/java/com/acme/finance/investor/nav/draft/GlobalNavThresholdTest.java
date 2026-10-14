package com.acme.finance.investor.nav.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalNavThresholdTest {
    @Test
    void startsInRequested() {
        GlobalNavThreshold item = GlobalNavThresholds.newGlobalNavThreshold("code-87", "title-631");
        assertEquals(GlobalNavThresholdStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        GlobalNavThreshold item = GlobalNavThresholds.newGlobalNavThreshold("code-87", "title-631");
        try {
            item.moveTo(GlobalNavThresholdStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalNavThresholdStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        GlobalNavThreshold item = GlobalNavThresholds.newGlobalNavThreshold("code-87", "title-631");
        item.setStatus(GlobalNavThresholdStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalNavThresholdStatus.REQUESTED), "move");
    }
}
