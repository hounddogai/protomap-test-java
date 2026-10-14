package com.acme.finance.spendctl.receipt.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptRuleTest {
    @Test
    void startsInNew() {
        ReceiptRule item = ReceiptRules.newReceiptRule("code-688", "title-48");
        assertEquals(ReceiptRuleStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        ReceiptRule item = ReceiptRules.newReceiptRule("code-688", "title-48");
        try {
            item.moveTo(ReceiptRuleStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReceiptRuleStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ReceiptRule item = ReceiptRules.newReceiptRule("code-688", "title-48");
        item.setStatus(ReceiptRuleStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReceiptRuleStatus.NEW), "move");
    }
}
