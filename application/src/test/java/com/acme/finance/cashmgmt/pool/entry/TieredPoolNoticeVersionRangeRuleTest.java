package com.acme.finance.cashmgmt.pool.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredPoolNoticeVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        TieredPoolNoticeVersionRangeRule rule = new TieredPoolNoticeVersionRangeRule(16, 80);
        TieredPoolNotice item = TieredPoolNotices.newTieredPoolNotice("x", "y");
        item.setVersion(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
