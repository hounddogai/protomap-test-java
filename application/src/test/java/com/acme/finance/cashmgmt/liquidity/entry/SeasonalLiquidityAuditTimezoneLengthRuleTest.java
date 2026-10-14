package com.acme.finance.cashmgmt.liquidity.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalLiquidityAuditTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        SeasonalLiquidityAuditTimezoneLengthRule rule = new SeasonalLiquidityAuditTimezoneLengthRule(3600);
        SeasonalLiquidityAudit item = SeasonalLiquidityAudits.newSeasonalLiquidityAudit("x", "y");
        item.setTimezone("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
