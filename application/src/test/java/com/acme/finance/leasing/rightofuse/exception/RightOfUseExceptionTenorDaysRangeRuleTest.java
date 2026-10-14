package com.acme.finance.leasing.rightofuse.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseExceptionTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        RightOfUseExceptionTenorDaysRangeRule rule = new RightOfUseExceptionTenorDaysRangeRule(16, 80);
        RightOfUseException item = RightOfUseExceptions.newRightOfUseException("x", "y");
        item.setTenorDays(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
