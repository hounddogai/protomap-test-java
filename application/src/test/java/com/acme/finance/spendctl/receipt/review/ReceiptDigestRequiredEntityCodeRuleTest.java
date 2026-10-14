package com.acme.finance.spendctl.receipt.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptDigestRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        ReceiptDigestRequiredEntityCodeRule rule = new ReceiptDigestRequiredEntityCodeRule("receipt digest needs an entry");
        ReceiptDigest item = ReceiptDigests.newReceiptDigest("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
