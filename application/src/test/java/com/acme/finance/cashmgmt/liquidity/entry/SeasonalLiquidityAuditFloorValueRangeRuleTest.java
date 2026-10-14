package com.acme.finance.cashmgmt.liquidity.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalLiquidityAuditFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        SeasonalLiquidityAuditFloorValueRangeRule rule = new SeasonalLiquidityAuditFloorValueRangeRule(6.2, 473.1);
        SeasonalLiquidityAudit item = SeasonalLiquidityAudits.newSeasonalLiquidityAudit("x", "y");
        item.setFloorValue(474.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
