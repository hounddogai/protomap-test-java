package com.acme.finance.spendctl.receipt.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedReceiptRuleTest {
    @Test
    void startsInRequested() {
        WeightedReceiptRule item = WeightedReceiptRules.newWeightedReceiptRule("code-800", "name-316");
        assertEquals(WeightedReceiptRuleStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        WeightedReceiptRule item = WeightedReceiptRules.newWeightedReceiptRule("code-800", "name-316");
        try {
            item.moveTo(WeightedReceiptRuleStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedReceiptRuleStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        WeightedReceiptRule item = WeightedReceiptRules.newWeightedReceiptRule("code-800", "name-316");
        item.setStatus(WeightedReceiptRuleStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedReceiptRuleStatus.REQUESTED), "move");
    }
}
