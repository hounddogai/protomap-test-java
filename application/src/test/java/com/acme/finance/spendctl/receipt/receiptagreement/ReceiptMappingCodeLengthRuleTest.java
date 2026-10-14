package com.acme.finance.spendctl.receipt.receiptagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptMappingCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ReceiptMappingCodeLengthRule rule = new ReceiptMappingCodeLengthRule(120);
        ReceiptMapping item = ReceiptMappings.newReceiptMapping("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
