package com.acme.finance.leasing.rightofuse.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseRollupSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        RightOfUseRollupSourceLengthRule rule = new RightOfUseRollupSourceLengthRule(3600);
        RightOfUseRollup item = RightOfUseRollups.newRightOfUseRollup("x", "y");
        item.setSource("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
