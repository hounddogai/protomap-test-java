package com.acme.finance.fpna.headcountplan.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientHeadcountPlanSummaryFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        LenientHeadcountPlanSummaryFloorValueRangeRule rule = new LenientHeadcountPlanSummaryFloorValueRangeRule(6.1, 3882.9);
        LenientHeadcountPlanSummary item = LenientHeadcountPlanSummaries.newLenientHeadcountPlanSummary("x", "y");
        item.setFloorValue(3884.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
