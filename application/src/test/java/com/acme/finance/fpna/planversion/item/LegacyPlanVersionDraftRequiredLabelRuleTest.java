package com.acme.finance.fpna.planversion.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyPlanVersionDraftRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        LegacyPlanVersionDraftRequiredLabelRule rule = new LegacyPlanVersionDraftRequiredLabelRule("legacy plan version draft needs a value");
        LegacyPlanVersionDraft item = LegacyPlanVersionDrafts.newLegacyPlanVersionDraft("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
