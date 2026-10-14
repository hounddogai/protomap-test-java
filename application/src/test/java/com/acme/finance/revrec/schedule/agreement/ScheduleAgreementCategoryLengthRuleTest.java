package com.acme.finance.revrec.schedule.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleAgreementCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        ScheduleAgreementCategoryLengthRule rule = new ScheduleAgreementCategoryLengthRule(1000);
        ScheduleAgreement item = ScheduleAgreements.newScheduleAgreement("x", "y");
        item.setCategory("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
