package com.acme.finance.regreport.submission.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionPlanRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        SubmissionPlanRequiredNameRule rule = new SubmissionPlanRequiredNameRule("submission plan needs a value");
        SubmissionPlan item = SubmissionPlans.newSubmissionPlan("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
