package com.acme.finance.spendctl.receipt.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptClaimRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ReceiptClaimRequiredTitleRule rule = new ReceiptClaimRequiredTitleRule("receipt claim needs this field");
        ReceiptClaim item = ReceiptClaims.newReceiptClaim("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
