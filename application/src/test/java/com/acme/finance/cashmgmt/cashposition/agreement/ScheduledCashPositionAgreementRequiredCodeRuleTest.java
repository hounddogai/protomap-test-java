package com.acme.finance.cashmgmt.cashposition.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledCashPositionAgreementRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScheduledCashPositionAgreementRequiredCodeRule rule = new ScheduledCashPositionAgreementRequiredCodeRule("scheduled cash position agreement needs this field");
        ScheduledCashPositionAgreement item = ScheduledCashPositionAgreements.newScheduledCashPositionAgreement("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
