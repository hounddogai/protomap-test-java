package com.acme.finance.fpna.planversion.item;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyPlanVersionDraftScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        LegacyPlanVersionDraftScoreRangeRule rule = new LegacyPlanVersionDraftScoreRangeRule(1.3, 2185.8);
        LegacyPlanVersionDraft item = LegacyPlanVersionDrafts.newLegacyPlanVersionDraft("x", "y");
        item.setScore(2187.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
