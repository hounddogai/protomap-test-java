package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptivePolicyBreachWindowTest {
    @Test
    void startsInPlanned() {
        AdaptivePolicyBreachWindow item = AdaptivePolicyBreachWindows.newAdaptivePolicyBreachWindow("code-399", "title-394");
        assertEquals(AdaptivePolicyBreachWindowStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        AdaptivePolicyBreachWindow item = AdaptivePolicyBreachWindows.newAdaptivePolicyBreachWindow("code-399", "title-394");
        try {
            item.moveTo(AdaptivePolicyBreachWindowStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptivePolicyBreachWindowStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        AdaptivePolicyBreachWindow item = AdaptivePolicyBreachWindows.newAdaptivePolicyBreachWindow("code-399", "title-394");
        item.setStatus(AdaptivePolicyBreachWindowStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptivePolicyBreachWindowStatus.PLANNED), "move");
    }
}
