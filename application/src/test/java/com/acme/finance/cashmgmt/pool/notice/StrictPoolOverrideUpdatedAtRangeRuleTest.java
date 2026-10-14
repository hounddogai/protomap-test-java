package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictPoolOverrideUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        StrictPoolOverrideUpdatedAtRangeRule rule = new StrictPoolOverrideUpdatedAtRangeRule(3600, 3600);
        StrictPoolOverride item = StrictPoolOverrides.newStrictPoolOverride("x", "y");
        item.setUpdatedAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
