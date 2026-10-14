package com.acme.finance.spendctl.receipt.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledReceiptAgreementCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        ScheduledReceiptAgreementCreatedAtRangeRule rule = new ScheduledReceiptAgreementCreatedAtRangeRule(255, 1000);
        ScheduledReceiptAgreement item = ScheduledReceiptAgreements.newScheduledReceiptAgreement("x", "y");
        item.setCreatedAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
