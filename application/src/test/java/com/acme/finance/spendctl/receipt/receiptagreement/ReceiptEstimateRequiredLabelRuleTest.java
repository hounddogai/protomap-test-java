package com.acme.finance.spendctl.receipt.receiptagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptEstimateRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ReceiptEstimateRequiredLabelRule rule = new ReceiptEstimateRequiredLabelRule("receipt estimate needs this field");
        ReceiptEstimate item = ReceiptEstimates.newReceiptEstimate("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
