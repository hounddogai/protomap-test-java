package com.acme.finance.fpna.headcountplan.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientHeadcountPlanSummaryCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        LenientHeadcountPlanSummaryCapacityRangeRule rule = new LenientHeadcountPlanSummaryCapacityRangeRule(80, 86400);
        LenientHeadcountPlanSummary item = LenientHeadcountPlanSummaries.newLenientHeadcountPlanSummary("x", "y");
        item.setCapacity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
