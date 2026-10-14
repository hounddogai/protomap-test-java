package com.acme.finance.leasing.rightofuse.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseExceptionRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        RightOfUseExceptionRateRangeRule rule = new RightOfUseExceptionRateRangeRule(3.6, 1877.9);
        RightOfUseException item = RightOfUseExceptions.newRightOfUseException("x", "y");
        item.setRate(1879.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
