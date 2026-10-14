package com.acme.finance.leasing.rightofuse.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseRollupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RightOfUseRollupRequiredCodeRule rule = new RightOfUseRollupRequiredCodeRule("right of use rollup needs a value");
        RightOfUseRollup item = RightOfUseRollups.newRightOfUseRollup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
