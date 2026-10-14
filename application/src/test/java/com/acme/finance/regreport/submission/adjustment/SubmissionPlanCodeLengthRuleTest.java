package com.acme.finance.regreport.submission.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionPlanCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SubmissionPlanCodeLengthRule rule = new SubmissionPlanCodeLengthRule(86400);
        SubmissionPlan item = SubmissionPlans.newSubmissionPlan("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
