package com.acme.finance.regreport.filing.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedFilingSnapshotCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        WeightedFilingSnapshotCostRangeRule rule = new WeightedFilingSnapshotCostRangeRule(1.2, 1885.6);
        WeightedFilingSnapshot item = WeightedFilingSnapshots.newWeightedFilingSnapshot("x", "y");
        item.setCost(1887.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
