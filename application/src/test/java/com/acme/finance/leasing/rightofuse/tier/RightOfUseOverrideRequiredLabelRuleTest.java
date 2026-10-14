package com.acme.finance.leasing.rightofuse.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseOverrideRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        RightOfUseOverrideRequiredLabelRule rule = new RightOfUseOverrideRequiredLabelRule("right of use override needs an entry");
        RightOfUseOverride item = RightOfUseOverrides.newRightOfUseOverride("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
