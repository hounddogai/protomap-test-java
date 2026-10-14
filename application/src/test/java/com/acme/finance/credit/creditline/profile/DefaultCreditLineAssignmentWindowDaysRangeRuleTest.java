package com.acme.finance.credit.creditline.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultCreditLineAssignmentWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        DefaultCreditLineAssignmentWindowDaysRangeRule rule = new DefaultCreditLineAssignmentWindowDaysRangeRule(16, 64);
        DefaultCreditLineAssignment item = DefaultCreditLineAssignments.newDefaultCreditLineAssignment("x", "y");
        item.setWindowDays(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
