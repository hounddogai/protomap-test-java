package com.acme.finance.cashmgmt.liquidity.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalLiquidityAuditRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        SeasonalLiquidityAuditRatioRangeRule rule = new SeasonalLiquidityAuditRatioRangeRule(5.2, 3921.4);
        SeasonalLiquidityAudit item = SeasonalLiquidityAudits.newSeasonalLiquidityAudit("x", "y");
        item.setRatio(3922.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
