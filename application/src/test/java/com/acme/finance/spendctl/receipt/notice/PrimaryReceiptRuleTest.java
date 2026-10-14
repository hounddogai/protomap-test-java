package com.acme.finance.spendctl.receipt.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryReceiptRuleTest {
    @Test
    void startsInNew() {
        PrimaryReceiptRule item = PrimaryReceiptRules.newPrimaryReceiptRule("code-377", "name-979");
        assertEquals(PrimaryReceiptRuleStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        PrimaryReceiptRule item = PrimaryReceiptRules.newPrimaryReceiptRule("code-377", "name-979");
        try {
            item.moveTo(PrimaryReceiptRuleStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryReceiptRuleStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PrimaryReceiptRule item = PrimaryReceiptRules.newPrimaryReceiptRule("code-377", "name-979");
        item.setStatus(PrimaryReceiptRuleStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryReceiptRuleStatus.NEW), "move");
    }
}
