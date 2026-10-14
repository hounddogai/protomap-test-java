package com.acme.finance.regreport.submission.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionPlanRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SubmissionPlanRequiredCodeRule rule = new SubmissionPlanRequiredCodeRule("submission plan needs a value");
        SubmissionPlan item = SubmissionPlans.newSubmissionPlan("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
