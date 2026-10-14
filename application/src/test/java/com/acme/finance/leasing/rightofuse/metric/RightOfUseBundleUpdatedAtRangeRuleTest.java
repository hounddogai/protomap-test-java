package com.acme.finance.leasing.rightofuse.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseBundleUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        RightOfUseBundleUpdatedAtRangeRule rule = new RightOfUseBundleUpdatedAtRangeRule(64, 80);
        RightOfUseBundle item = RightOfUseBundles.newRightOfUseBundle("x", "y");
        item.setUpdatedAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
