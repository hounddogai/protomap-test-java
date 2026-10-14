package com.acme.finance.spendctl.receipt.receiptagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptMappingGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        ReceiptMappingGlAccountLengthRule rule = new ReceiptMappingGlAccountLengthRule(3600);
        ReceiptMapping item = ReceiptMappings.newReceiptMapping("x", "y");
        item.setGlAccount("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
