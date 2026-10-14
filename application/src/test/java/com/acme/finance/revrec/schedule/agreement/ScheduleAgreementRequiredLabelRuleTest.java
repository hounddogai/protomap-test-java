package com.acme.finance.revrec.schedule.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleAgreementRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ScheduleAgreementRequiredLabelRule rule = new ScheduleAgreementRequiredLabelRule("schedule agreement needs a value");
        ScheduleAgreement item = ScheduleAgreements.newScheduleAgreement("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
