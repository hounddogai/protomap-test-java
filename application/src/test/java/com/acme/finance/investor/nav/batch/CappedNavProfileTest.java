package com.acme.finance.investor.nav.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedNavProfileTest {
    @Test
    void startsInNew() {
        CappedNavProfile item = CappedNavProfiles.newCappedNavProfile("code-796", "name-584");
        assertEquals(CappedNavProfileStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        CappedNavProfile item = CappedNavProfiles.newCappedNavProfile("code-796", "name-584");
        try {
            item.moveTo(CappedNavProfileStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedNavProfileStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        CappedNavProfile item = CappedNavProfiles.newCappedNavProfile("code-796", "name-584");
        item.setStatus(CappedNavProfileStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedNavProfileStatus.NEW), "move");
    }
}
