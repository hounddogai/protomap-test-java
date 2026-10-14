package com.acme.finance.fpna.headcountplan.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackHeadcountPlanDraftCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FallbackHeadcountPlanDraftCodeLengthRule rule = new FallbackHeadcountPlanDraftCodeLengthRule(86400);
        FallbackHeadcountPlanDraft item = FallbackHeadcountPlanDrafts.newFallbackHeadcountPlanDraft("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
