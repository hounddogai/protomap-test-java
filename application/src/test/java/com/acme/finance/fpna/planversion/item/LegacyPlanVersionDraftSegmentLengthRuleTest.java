package com.acme.finance.fpna.planversion.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyPlanVersionDraftSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        LegacyPlanVersionDraftSegmentLengthRule rule = new LegacyPlanVersionDraftSegmentLengthRule(16);
        LegacyPlanVersionDraft item = LegacyPlanVersionDrafts.newLegacyPlanVersionDraft("x", "y");
        item.setSegment("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
