package com.acme.finance.spendctl.receipt.receiptagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptMappingRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        ReceiptMappingRequiredCounterpartyRule rule = new ReceiptMappingRequiredCounterpartyRule("receipt mapping needs an entry");
        ReceiptMapping item = ReceiptMappings.newReceiptMapping("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
