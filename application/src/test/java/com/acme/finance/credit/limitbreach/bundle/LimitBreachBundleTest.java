package com.acme.finance.credit.limitbreach.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachBundleTest {
    @Test
    void startsInNew() {
        LimitBreachBundle item = LimitBreachBundles.newLimitBreachBundle("code-393", "label-427");
        assertEquals(LimitBreachBundleStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        LimitBreachBundle item = LimitBreachBundles.newLimitBreachBundle("code-393", "label-427");
        try {
            item.moveTo(LimitBreachBundleStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LimitBreachBundleStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LimitBreachBundle item = LimitBreachBundles.newLimitBreachBundle("code-393", "label-427");
        item.setStatus(LimitBreachBundleStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LimitBreachBundleStatus.NEW), "move");
    }
}
