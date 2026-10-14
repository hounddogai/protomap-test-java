package com.acme.finance.spendctl.receipt.receiptagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptMappingRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ReceiptMappingRequiredLabelRule rule = new ReceiptMappingRequiredLabelRule("receipt mapping needs this field");
        ReceiptMapping item = ReceiptMappings.newReceiptMapping("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
