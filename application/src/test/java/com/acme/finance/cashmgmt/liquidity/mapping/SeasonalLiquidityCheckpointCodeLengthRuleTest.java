package com.acme.finance.cashmgmt.liquidity.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalLiquidityCheckpointCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SeasonalLiquidityCheckpointCodeLengthRule rule = new SeasonalLiquidityCheckpointCodeLengthRule(86400);
        SeasonalLiquidityCheckpoint item = SeasonalLiquidityCheckpoints.newSeasonalLiquidityCheckpoint("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
