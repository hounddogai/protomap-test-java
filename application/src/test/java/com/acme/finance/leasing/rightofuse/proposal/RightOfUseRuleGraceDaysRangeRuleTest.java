package com.acme.finance.leasing.rightofuse.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseRuleGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        RightOfUseRuleGraceDaysRangeRule rule = new RightOfUseRuleGraceDaysRangeRule(120, 86400);
        RightOfUseRule item = RightOfUseRules.newRightOfUseRule("x", "y");
        item.setGraceDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
