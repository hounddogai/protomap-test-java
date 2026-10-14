package com.acme.finance.spendctl.purchasecard.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardProfileTest {
    @Test
    void startsInIdle() {
        PurchaseCardProfile item = PurchaseCardProfiles.newPurchaseCardProfile("code-741", "label-222");
        assertEquals(PurchaseCardProfileStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        PurchaseCardProfile item = PurchaseCardProfiles.newPurchaseCardProfile("code-741", "label-222");
        try {
            item.moveTo(PurchaseCardProfileStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PurchaseCardProfileStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PurchaseCardProfile item = PurchaseCardProfiles.newPurchaseCardProfile("code-741", "label-222");
        item.setStatus(PurchaseCardProfileStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PurchaseCardProfileStatus.IDLE), "move");
    }
}
