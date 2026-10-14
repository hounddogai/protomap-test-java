package com.acme.finance.leasing.rightofuse.useplan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseEstimateTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        RightOfUseEstimateTitleLengthRule rule = new RightOfUseEstimateTitleLengthRule(1000);
        RightOfUseEstimate item = RightOfUseEstimates.newRightOfUseEstimate("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
