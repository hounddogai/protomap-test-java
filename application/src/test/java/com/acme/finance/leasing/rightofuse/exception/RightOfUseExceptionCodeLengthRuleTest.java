package com.acme.finance.leasing.rightofuse.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseExceptionCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RightOfUseExceptionCodeLengthRule rule = new RightOfUseExceptionCodeLengthRule(16);
        RightOfUseException item = RightOfUseExceptions.newRightOfUseException("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
