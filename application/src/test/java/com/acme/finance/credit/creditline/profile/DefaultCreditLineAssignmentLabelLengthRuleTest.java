package com.acme.finance.credit.creditline.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultCreditLineAssignmentLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        DefaultCreditLineAssignmentLabelLengthRule rule = new DefaultCreditLineAssignmentLabelLengthRule(64);
        DefaultCreditLineAssignment item = DefaultCreditLineAssignments.newDefaultCreditLineAssignment("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
