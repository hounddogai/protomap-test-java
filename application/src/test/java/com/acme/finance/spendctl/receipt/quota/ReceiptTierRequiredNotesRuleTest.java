package com.acme.finance.spendctl.receipt.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptTierRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        ReceiptTierRequiredNotesRule rule = new ReceiptTierRequiredNotesRule("receipt tier needs this field");
        ReceiptTier item = ReceiptTiers.newReceiptTier("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
