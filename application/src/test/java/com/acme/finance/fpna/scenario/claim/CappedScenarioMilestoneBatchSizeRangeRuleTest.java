package com.acme.finance.fpna.scenario.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedScenarioMilestoneBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        CappedScenarioMilestoneBatchSizeRangeRule rule = new CappedScenarioMilestoneBatchSizeRangeRule(120, 120);
        CappedScenarioMilestone item = CappedScenarioMilestones.newCappedScenarioMilestone("x", "y");
        item.setBatchSize(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
