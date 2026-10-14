package com.acme.finance.leasing.rightofuse.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseBundleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RightOfUseBundleRequiredCodeRule rule = new RightOfUseBundleRequiredCodeRule("right of use bundle needs an entry");
        RightOfUseBundle item = RightOfUseBundles.newRightOfUseBundle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
