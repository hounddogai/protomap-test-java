package com.acme.finance.fpna.headcountplan.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientHeadcountPlanSummaryRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LenientHeadcountPlanSummaryRequiredCodeRule rule = new LenientHeadcountPlanSummaryRequiredCodeRule("lenient headcount plan summary needs a value");
        LenientHeadcountPlanSummary item = LenientHeadcountPlanSummaries.newLenientHeadcountPlanSummary("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
