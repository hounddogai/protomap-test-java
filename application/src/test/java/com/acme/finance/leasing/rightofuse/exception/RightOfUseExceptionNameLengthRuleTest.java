package com.acme.finance.leasing.rightofuse.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseExceptionNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RightOfUseExceptionNameLengthRule rule = new RightOfUseExceptionNameLengthRule(255);
        RightOfUseException item = RightOfUseExceptions.newRightOfUseException("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
