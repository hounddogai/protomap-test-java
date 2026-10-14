package com.acme.finance.leasing.rightofuse.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveRightOfUseTargetPhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        AdaptiveRightOfUseTargetPhoneLengthRule rule = new AdaptiveRightOfUseTargetPhoneLengthRule(120);
        AdaptiveRightOfUseTarget item = AdaptiveRightOfUseTargets.newAdaptiveRightOfUseTarget("x", "y");
        item.setPhone("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
