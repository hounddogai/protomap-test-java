package com.acme.finance.spendctl.receipt.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptTierRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ReceiptTierRequiredLabelRule rule = new ReceiptTierRequiredLabelRule("receipt tier needs an entry");
        ReceiptTier item = ReceiptTiers.newReceiptTier("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
