package com.acme.finance.fpna.planversion.versionrollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyPlanVersionRollupTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        LegacyPlanVersionRollupTitleLengthRule rule = new LegacyPlanVersionRollupTitleLengthRule(86400);
        LegacyPlanVersionRollup item = LegacyPlanVersionRollups.newLegacyPlanVersionRollup("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
