package com.acme.finance.spendctl.purchasecard.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardRuleTest {
    @Test
    void startsInPlanned() {
        PurchaseCardRule item = PurchaseCardRules.newPurchaseCardRule("code-790", "title-927");
        assertEquals(PurchaseCardRuleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        PurchaseCardRule item = PurchaseCardRules.newPurchaseCardRule("code-790", "title-927");
        try {
            item.moveTo(PurchaseCardRuleStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PurchaseCardRuleStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PurchaseCardRule item = PurchaseCardRules.newPurchaseCardRule("code-790", "title-927");
        item.setStatus(PurchaseCardRuleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PurchaseCardRuleStatus.PLANNED), "move");
    }
}
