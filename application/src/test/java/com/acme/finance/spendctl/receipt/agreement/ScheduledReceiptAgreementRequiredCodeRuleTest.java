package com.acme.finance.spendctl.receipt.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledReceiptAgreementRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScheduledReceiptAgreementRequiredCodeRule rule = new ScheduledReceiptAgreementRequiredCodeRule("scheduled receipt agreement needs this field");
        ScheduledReceiptAgreement item = ScheduledReceiptAgreements.newScheduledReceiptAgreement("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
