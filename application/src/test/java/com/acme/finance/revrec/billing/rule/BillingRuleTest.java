package com.acme.finance.revrec.billing.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingRuleTest {
    @Test
    void startsInPlanned() {
        BillingRule item = BillingRules.newBillingRule("code-240", "label-296");
        assertEquals(BillingRuleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        BillingRule item = BillingRules.newBillingRule("code-240", "label-296");
        try {
            item.moveTo(BillingRuleStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BillingRuleStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        BillingRule item = BillingRules.newBillingRule("code-240", "label-296");
        item.setStatus(BillingRuleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BillingRuleStatus.PLANNED), "move");
    }
}
