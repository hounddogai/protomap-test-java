package com.acme.finance.spendctl.receipt.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalReceiptRuleTest {
    @Test
    void startsInCreated() {
        RegionalReceiptRule item = RegionalReceiptRules.newRegionalReceiptRule("code-263", "title-535");
        assertEquals(RegionalReceiptRuleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        RegionalReceiptRule item = RegionalReceiptRules.newRegionalReceiptRule("code-263", "title-535");
        try {
            item.moveTo(RegionalReceiptRuleStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalReceiptRuleStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RegionalReceiptRule item = RegionalReceiptRules.newRegionalReceiptRule("code-263", "title-535");
        item.setStatus(RegionalReceiptRuleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalReceiptRuleStatus.CREATED), "move");
    }
}
