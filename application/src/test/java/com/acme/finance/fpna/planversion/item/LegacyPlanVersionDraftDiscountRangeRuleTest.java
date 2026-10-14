package com.acme.finance.fpna.planversion.item;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyPlanVersionDraftDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        LegacyPlanVersionDraftDiscountRangeRule rule = new LegacyPlanVersionDraftDiscountRangeRule(6.3, 4596.1);
        LegacyPlanVersionDraft item = LegacyPlanVersionDrafts.newLegacyPlanVersionDraft("x", "y");
        item.setDiscount(4597.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
