package com.acme.finance.cashmgmt.liquidity.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalLiquidityCheckpointRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        SeasonalLiquidityCheckpointRequiredLabelRule rule = new SeasonalLiquidityCheckpointRequiredLabelRule("seasonal liquidity checkpoint needs an entry");
        SeasonalLiquidityCheckpoint item = SeasonalLiquidityCheckpoints.newSeasonalLiquidityCheckpoint("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
