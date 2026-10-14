package com.acme.finance.cashmgmt.liquidity.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalLiquidityAuditApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        SeasonalLiquidityAuditApprovalLimitRangeRule rule = new SeasonalLiquidityAuditApprovalLimitRangeRule(3.6, 443.5);
        SeasonalLiquidityAudit item = SeasonalLiquidityAudits.newSeasonalLiquidityAudit("x", "y");
        item.setApprovalLimit(445.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
