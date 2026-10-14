package com.acme.finance.cashmgmt.liquidity.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityDigestLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        LiquidityDigestLimitRangeRule rule = new LiquidityDigestLimitRangeRule(16, 80);
        LiquidityDigest item = LiquidityDigests.newLiquidityDigest("x", "y");
        item.setLimit(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
