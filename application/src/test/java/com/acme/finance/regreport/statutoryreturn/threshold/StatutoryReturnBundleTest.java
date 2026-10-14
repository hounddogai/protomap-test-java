package com.acme.finance.regreport.statutoryreturn.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnBundleTest {
    @Test
    void startsInPlanned() {
        StatutoryReturnBundle item = StatutoryReturnBundles.newStatutoryReturnBundle("code-745", "title-869");
        assertEquals(StatutoryReturnBundleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        StatutoryReturnBundle item = StatutoryReturnBundles.newStatutoryReturnBundle("code-745", "title-869");
        try {
            item.moveTo(StatutoryReturnBundleStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StatutoryReturnBundleStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        StatutoryReturnBundle item = StatutoryReturnBundles.newStatutoryReturnBundle("code-745", "title-869");
        item.setStatus(StatutoryReturnBundleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StatutoryReturnBundleStatus.PLANNED), "move");
    }
}
