package com.acme.finance.cashmgmt.cashposition.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledCashPositionAgreementCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ScheduledCashPositionAgreementCodeLengthRule rule = new ScheduledCashPositionAgreementCodeLengthRule(64);
        ScheduledCashPositionAgreement item = ScheduledCashPositionAgreements.newScheduledCashPositionAgreement("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
