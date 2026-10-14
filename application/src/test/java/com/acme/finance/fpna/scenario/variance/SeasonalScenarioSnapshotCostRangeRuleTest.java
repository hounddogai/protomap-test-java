package com.acme.finance.fpna.scenario.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalScenarioSnapshotCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        SeasonalScenarioSnapshotCostRangeRule rule = new SeasonalScenarioSnapshotCostRangeRule(2.3, 2573.1);
        SeasonalScenarioSnapshot item = SeasonalScenarioSnapshots.newSeasonalScenarioSnapshot("x", "y");
        item.setCost(2574.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
