package com.acme.finance.spendctl.spendlimit.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitTargetLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        SpendLimitTargetLabelLengthRule rule = new SpendLimitTargetLabelLengthRule(255);
        SpendLimitTarget item = SpendLimitTargets.newSpendLimitTarget("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
