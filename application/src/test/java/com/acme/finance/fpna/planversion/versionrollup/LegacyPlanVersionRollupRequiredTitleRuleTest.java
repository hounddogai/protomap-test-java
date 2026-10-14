package com.acme.finance.fpna.planversion.versionrollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyPlanVersionRollupRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        LegacyPlanVersionRollupRequiredTitleRule rule = new LegacyPlanVersionRollupRequiredTitleRule("legacy plan version rollup needs this field");
        LegacyPlanVersionRollup item = LegacyPlanVersionRollups.newLegacyPlanVersionRollup("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
