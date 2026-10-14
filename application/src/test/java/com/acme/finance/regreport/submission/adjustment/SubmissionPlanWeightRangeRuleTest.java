package com.acme.finance.regreport.submission.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionPlanWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        SubmissionPlanWeightRangeRule rule = new SubmissionPlanWeightRangeRule(4.9, 1347.6);
        SubmissionPlan item = SubmissionPlans.newSubmissionPlan("x", "y");
        item.setWeight(1349.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
