package com.acme.finance.regreport.statutoryreturn.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnMilestoneBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        StatutoryReturnMilestoneBatchSizeRangeRule rule = new StatutoryReturnMilestoneBatchSizeRangeRule(86400, 86400);
        StatutoryReturnMilestone item = StatutoryReturnMilestones.newStatutoryReturnMilestone("x", "y");
        item.setBatchSize(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
