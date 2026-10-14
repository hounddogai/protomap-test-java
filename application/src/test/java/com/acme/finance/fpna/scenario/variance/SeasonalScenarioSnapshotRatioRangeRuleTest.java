package com.acme.finance.fpna.scenario.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalScenarioSnapshotRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        SeasonalScenarioSnapshotRatioRangeRule rule = new SeasonalScenarioSnapshotRatioRangeRule(0.2, 2673.8);
        SeasonalScenarioSnapshot item = SeasonalScenarioSnapshots.newSeasonalScenarioSnapshot("x", "y");
        item.setRatio(2675.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
