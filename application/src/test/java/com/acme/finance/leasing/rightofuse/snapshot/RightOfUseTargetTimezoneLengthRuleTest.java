package com.acme.finance.leasing.rightofuse.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseTargetTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        RightOfUseTargetTimezoneLengthRule rule = new RightOfUseTargetTimezoneLengthRule(1000);
        RightOfUseTarget item = RightOfUseTargets.newRightOfUseTarget("x", "y");
        item.setTimezone("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
