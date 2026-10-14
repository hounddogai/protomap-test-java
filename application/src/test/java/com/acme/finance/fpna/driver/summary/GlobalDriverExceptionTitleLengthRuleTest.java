package com.acme.finance.fpna.driver.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalDriverExceptionTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        GlobalDriverExceptionTitleLengthRule rule = new GlobalDriverExceptionTitleLengthRule(86400);
        GlobalDriverException item = GlobalDriverExceptions.newGlobalDriverException("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
