package com.acme.finance.fpna.driver.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalDriverMilestoneLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        GlobalDriverMilestoneLabelLengthRule rule = new GlobalDriverMilestoneLabelLengthRule(80);
        GlobalDriverMilestone item = GlobalDriverMilestones.newGlobalDriverMilestone("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
