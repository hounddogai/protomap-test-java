package com.acme.finance.cashmgmt.liquidity.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityExceptionApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        LiquidityExceptionApprovalLimitRangeRule rule = new LiquidityExceptionApprovalLimitRangeRule(1.3, 4951.9);
        LiquidityException item = LiquidityExceptions.newLiquidityException("x", "y");
        item.setApprovalLimit(4953.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
