package com.acme.finance.fpna.planversion.item;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyPlanVersionDraftExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        LegacyPlanVersionDraftExposureRangeRule rule = new LegacyPlanVersionDraftExposureRangeRule(7.5, 2350.5);
        LegacyPlanVersionDraft item = LegacyPlanVersionDrafts.newLegacyPlanVersionDraft("x", "y");
        item.setExposure(2352.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
