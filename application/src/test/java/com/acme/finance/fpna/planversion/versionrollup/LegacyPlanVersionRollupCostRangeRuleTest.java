package com.acme.finance.fpna.planversion.versionrollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyPlanVersionRollupCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        LegacyPlanVersionRollupCostRangeRule rule = new LegacyPlanVersionRollupCostRangeRule(2.4, 1350.2);
        LegacyPlanVersionRollup item = LegacyPlanVersionRollups.newLegacyPlanVersionRollup("x", "y");
        item.setCost(1351.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
