package com.acme.finance.cashmgmt.pool.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredPoolNoticeFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        TieredPoolNoticeFxRateRangeRule rule = new TieredPoolNoticeFxRateRangeRule(6.2, 4411.4);
        TieredPoolNotice item = TieredPoolNotices.newTieredPoolNotice("x", "y");
        item.setFxRate(4412.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
