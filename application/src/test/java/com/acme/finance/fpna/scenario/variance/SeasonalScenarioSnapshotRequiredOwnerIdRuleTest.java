package com.acme.finance.fpna.scenario.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalScenarioSnapshotRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        SeasonalScenarioSnapshotRequiredOwnerIdRule rule = new SeasonalScenarioSnapshotRequiredOwnerIdRule("seasonal scenario snapshot needs a value");
        SeasonalScenarioSnapshot item = SeasonalScenarioSnapshots.newSeasonalScenarioSnapshot("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
