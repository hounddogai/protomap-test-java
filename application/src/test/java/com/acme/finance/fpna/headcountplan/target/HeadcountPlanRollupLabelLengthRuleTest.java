package com.acme.finance.fpna.headcountplan.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanRollupLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        HeadcountPlanRollupLabelLengthRule rule = new HeadcountPlanRollupLabelLengthRule(255);
        HeadcountPlanRollup item = HeadcountPlanRollups.newHeadcountPlanRollup("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
