package com.acme.finance.spendctl.receipt.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptTierAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        ReceiptTierAttemptsRangeRule rule = new ReceiptTierAttemptsRangeRule(64, 1000);
        ReceiptTier item = ReceiptTiers.newReceiptTier("x", "y");
        item.setAttempts(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
