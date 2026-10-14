package com.acme.finance.fpna.headcountplan.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanSummaryRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        HeadcountPlanSummaryRequiredDescriptionRule rule = new HeadcountPlanSummaryRequiredDescriptionRule("headcount plan summary needs a value");
        HeadcountPlanSummary item = HeadcountPlanSummaries.newHeadcountPlanSummary("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
