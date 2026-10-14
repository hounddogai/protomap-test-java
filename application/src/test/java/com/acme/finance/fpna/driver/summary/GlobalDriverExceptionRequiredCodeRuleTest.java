package com.acme.finance.fpna.driver.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalDriverExceptionRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        GlobalDriverExceptionRequiredCodeRule rule = new GlobalDriverExceptionRequiredCodeRule("global driver exception needs this field");
        GlobalDriverException item = GlobalDriverExceptions.newGlobalDriverException("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
