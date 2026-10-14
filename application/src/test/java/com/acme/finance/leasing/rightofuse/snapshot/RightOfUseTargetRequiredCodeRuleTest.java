package com.acme.finance.leasing.rightofuse.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseTargetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RightOfUseTargetRequiredCodeRule rule = new RightOfUseTargetRequiredCodeRule("right of use target needs an entry");
        RightOfUseTarget item = RightOfUseTargets.newRightOfUseTarget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
