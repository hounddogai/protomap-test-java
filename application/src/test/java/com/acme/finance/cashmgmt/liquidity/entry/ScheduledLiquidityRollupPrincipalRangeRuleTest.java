package com.acme.finance.cashmgmt.liquidity.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledLiquidityRollupPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        ScheduledLiquidityRollupPrincipalRangeRule rule = new ScheduledLiquidityRollupPrincipalRangeRule(3.6, 1657.3);
        ScheduledLiquidityRollup item = ScheduledLiquidityRollups.newScheduledLiquidityRollup("x", "y");
        item.setPrincipal(1658.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
