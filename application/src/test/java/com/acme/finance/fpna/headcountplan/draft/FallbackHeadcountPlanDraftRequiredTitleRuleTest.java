package com.acme.finance.fpna.headcountplan.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackHeadcountPlanDraftRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        FallbackHeadcountPlanDraftRequiredTitleRule rule = new FallbackHeadcountPlanDraftRequiredTitleRule("fallback headcount plan draft needs an entry");
        FallbackHeadcountPlanDraft item = FallbackHeadcountPlanDrafts.newFallbackHeadcountPlanDraft("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
