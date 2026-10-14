package com.acme.finance.leasing.rightofuse.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseBundleMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        RightOfUseBundleMinimumRangeRule rule = new RightOfUseBundleMinimumRangeRule(5.1, 4552.9);
        RightOfUseBundle item = RightOfUseBundles.newRightOfUseBundle("x", "y");
        item.setMinimum(4554.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
