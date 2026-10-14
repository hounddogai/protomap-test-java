package com.acme.finance.taxops.taxreturn.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictTaxReturnOverrideTest {
    @Test
    void startsInNew() {
        StrictTaxReturnOverride item = StrictTaxReturnOverrides.newStrictTaxReturnOverride("code-762", "label-823");
        assertEquals(StrictTaxReturnOverrideStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        StrictTaxReturnOverride item = StrictTaxReturnOverrides.newStrictTaxReturnOverride("code-762", "label-823");
        try {
            item.moveTo(StrictTaxReturnOverrideStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictTaxReturnOverrideStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        StrictTaxReturnOverride item = StrictTaxReturnOverrides.newStrictTaxReturnOverride("code-762", "label-823");
        item.setStatus(StrictTaxReturnOverrideStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictTaxReturnOverrideStatus.NEW), "move");
    }
}
