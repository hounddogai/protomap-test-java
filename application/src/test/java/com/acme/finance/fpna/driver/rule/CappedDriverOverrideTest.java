package com.acme.finance.fpna.driver.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedDriverOverrideTest {
    @Test
    void startsInNew() {
        CappedDriverOverride item = CappedDriverOverrides.newCappedDriverOverride("code-59", "label-821");
        assertEquals(CappedDriverOverrideStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        CappedDriverOverride item = CappedDriverOverrides.newCappedDriverOverride("code-59", "label-821");
        try {
            item.moveTo(CappedDriverOverrideStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedDriverOverrideStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        CappedDriverOverride item = CappedDriverOverrides.newCappedDriverOverride("code-59", "label-821");
        item.setStatus(CappedDriverOverrideStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedDriverOverrideStatus.NEW), "move");
    }
}
