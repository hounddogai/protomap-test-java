package com.acme.finance.fpna.headcountplan.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackHeadcountPlanDraftAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        FallbackHeadcountPlanDraftAttemptsRangeRule rule = new FallbackHeadcountPlanDraftAttemptsRangeRule(16, 120);
        FallbackHeadcountPlanDraft item = FallbackHeadcountPlanDrafts.newFallbackHeadcountPlanDraft("x", "y");
        item.setAttempts(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
