package com.acme.finance.spendctl.receipt.receiptagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptEstimateRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ReceiptEstimateRequiredTitleRule rule = new ReceiptEstimateRequiredTitleRule("receipt estimate needs this field");
        ReceiptEstimate item = ReceiptEstimates.newReceiptEstimate("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
