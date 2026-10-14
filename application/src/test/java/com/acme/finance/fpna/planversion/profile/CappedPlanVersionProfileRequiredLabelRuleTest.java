package com.acme.finance.fpna.planversion.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedPlanVersionProfileRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        CappedPlanVersionProfileRequiredLabelRule rule = new CappedPlanVersionProfileRequiredLabelRule("capped plan version profile needs this field");
        CappedPlanVersionProfile item = CappedPlanVersionProfiles.newCappedPlanVersionProfile("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
