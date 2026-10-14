package com.acme.finance.cashmgmt.liquidity.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictLiquidityNoticeRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        StrictLiquidityNoticeRevisionRangeRule rule = new StrictLiquidityNoticeRevisionRangeRule(3600, 86400);
        StrictLiquidityNotice item = StrictLiquidityNotices.newStrictLiquidityNotice("x", "y");
        item.setRevision(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
