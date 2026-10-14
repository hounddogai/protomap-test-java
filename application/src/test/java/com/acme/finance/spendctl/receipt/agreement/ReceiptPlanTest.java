package com.acme.finance.spendctl.receipt.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptPlanTest {
    @Test
    void startsInCreated() {
        ReceiptPlan item = ReceiptPlans.newReceiptPlan("code-515", "name-414");
        assertEquals(ReceiptPlanStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        ReceiptPlan item = ReceiptPlans.newReceiptPlan("code-515", "name-414");
        try {
            item.moveTo(ReceiptPlanStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReceiptPlanStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ReceiptPlan item = ReceiptPlans.newReceiptPlan("code-515", "name-414");
        item.setStatus(ReceiptPlanStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReceiptPlanStatus.CREATED), "move");
    }
}
