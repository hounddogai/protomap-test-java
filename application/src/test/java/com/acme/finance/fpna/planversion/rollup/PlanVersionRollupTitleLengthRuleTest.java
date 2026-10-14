package com.acme.finance.fpna.planversion.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionRollupTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PlanVersionRollupTitleLengthRule rule = new PlanVersionRollupTitleLengthRule(3600);
        PlanVersionRollup item = PlanVersionRollups.newPlanVersionRollup("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
