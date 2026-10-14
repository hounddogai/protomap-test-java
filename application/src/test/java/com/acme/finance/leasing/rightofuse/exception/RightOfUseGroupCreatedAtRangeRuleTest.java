package com.acme.finance.leasing.rightofuse.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseGroupCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        RightOfUseGroupCreatedAtRangeRule rule = new RightOfUseGroupCreatedAtRangeRule(16, 86400);
        RightOfUseGroup item = RightOfUseGroups.newRightOfUseGroup("x", "y");
        item.setCreatedAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
