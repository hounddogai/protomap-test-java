package com.acme.finance.cashmgmt.cashposition.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledCashPositionAgreementRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ScheduledCashPositionAgreementRequiredLabelRule rule = new ScheduledCashPositionAgreementRequiredLabelRule("scheduled cash position agreement needs a value");
        ScheduledCashPositionAgreement item = ScheduledCashPositionAgreements.newScheduledCashPositionAgreement("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
