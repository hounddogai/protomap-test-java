package com.acme.finance.fpna.planversion.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledPlanVersionRollupRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ScheduledPlanVersionRollupRequiredLabelRule rule = new ScheduledPlanVersionRollupRequiredLabelRule("scheduled plan version rollup needs an entry");
        ScheduledPlanVersionRollup item = ScheduledPlanVersionRollups.newScheduledPlanVersionRollup("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
