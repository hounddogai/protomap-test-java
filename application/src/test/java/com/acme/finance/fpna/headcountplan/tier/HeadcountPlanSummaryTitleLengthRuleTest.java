package com.acme.finance.fpna.headcountplan.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanSummaryTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        HeadcountPlanSummaryTitleLengthRule rule = new HeadcountPlanSummaryTitleLengthRule(120);
        HeadcountPlanSummary item = HeadcountPlanSummaries.newHeadcountPlanSummary("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
