package com.acme.finance.leasing.rightofuse.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseExceptionCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        RightOfUseExceptionCeilingRangeRule rule = new RightOfUseExceptionCeilingRangeRule(8.0, 1153.7);
        RightOfUseException item = RightOfUseExceptions.newRightOfUseException("x", "y");
        item.setCeiling(1155.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
