package com.acme.finance.leasing.rightofuse.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseTargetRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        RightOfUseTargetRequiredContactEmailRule rule = new RightOfUseTargetRequiredContactEmailRule("right of use target needs this field");
        RightOfUseTarget item = RightOfUseTargets.newRightOfUseTarget("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
