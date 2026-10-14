package com.acme.finance.leasing.rightofuse.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseBaselineAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        RightOfUseBaselineAttemptsRangeRule rule = new RightOfUseBaselineAttemptsRangeRule(64, 86400);
        RightOfUseBaseline item = RightOfUseBaselines.newRightOfUseBaseline("x", "y");
        item.setAttempts(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
