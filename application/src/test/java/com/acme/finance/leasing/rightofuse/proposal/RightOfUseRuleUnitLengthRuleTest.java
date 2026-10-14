package com.acme.finance.leasing.rightofuse.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseRuleUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        RightOfUseRuleUnitLengthRule rule = new RightOfUseRuleUnitLengthRule(32);
        RightOfUseRule item = RightOfUseRules.newRightOfUseRule("x", "y");
        item.setUnit("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
