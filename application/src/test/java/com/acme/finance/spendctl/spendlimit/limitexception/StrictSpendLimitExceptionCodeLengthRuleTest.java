package com.acme.finance.spendctl.spendlimit.limitexception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictSpendLimitExceptionCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StrictSpendLimitExceptionCodeLengthRule rule = new StrictSpendLimitExceptionCodeLengthRule(3600);
        StrictSpendLimitException item = StrictSpendLimitExceptions.newStrictSpendLimitException("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
