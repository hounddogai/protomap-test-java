package com.acme.finance.fpna.planversion.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedPlanVersionItemRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        CappedPlanVersionItemRequiredLabelRule rule = new CappedPlanVersionItemRequiredLabelRule("capped plan version item needs this field");
        CappedPlanVersionItem item = CappedPlanVersionItems.newCappedPlanVersionItem("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
