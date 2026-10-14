package com.acme.finance.leasing.rightofuse.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseTargetRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RightOfUseTargetRequiredNameRule rule = new RightOfUseTargetRequiredNameRule("right of use target needs this field");
        RightOfUseTarget item = RightOfUseTargets.newRightOfUseTarget("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
