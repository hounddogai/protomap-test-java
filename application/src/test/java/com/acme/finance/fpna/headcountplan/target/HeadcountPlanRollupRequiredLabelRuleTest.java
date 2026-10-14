package com.acme.finance.fpna.headcountplan.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanRollupRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        HeadcountPlanRollupRequiredLabelRule rule = new HeadcountPlanRollupRequiredLabelRule("headcount plan rollup needs an entry");
        HeadcountPlanRollup item = HeadcountPlanRollups.newHeadcountPlanRollup("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
