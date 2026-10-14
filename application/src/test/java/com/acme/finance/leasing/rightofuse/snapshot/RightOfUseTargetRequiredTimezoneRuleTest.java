package com.acme.finance.leasing.rightofuse.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseTargetRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        RightOfUseTargetRequiredTimezoneRule rule = new RightOfUseTargetRequiredTimezoneRule("right of use target needs this field");
        RightOfUseTarget item = RightOfUseTargets.newRightOfUseTarget("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
