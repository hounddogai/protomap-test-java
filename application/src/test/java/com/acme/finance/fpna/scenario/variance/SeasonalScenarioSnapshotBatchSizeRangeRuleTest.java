package com.acme.finance.fpna.scenario.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalScenarioSnapshotBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        SeasonalScenarioSnapshotBatchSizeRangeRule rule = new SeasonalScenarioSnapshotBatchSizeRangeRule(80, 80);
        SeasonalScenarioSnapshot item = SeasonalScenarioSnapshots.newSeasonalScenarioSnapshot("x", "y");
        item.setBatchSize(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
