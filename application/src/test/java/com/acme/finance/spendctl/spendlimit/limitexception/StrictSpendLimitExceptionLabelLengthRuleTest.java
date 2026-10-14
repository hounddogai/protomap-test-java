package com.acme.finance.spendctl.spendlimit.limitexception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictSpendLimitExceptionLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        StrictSpendLimitExceptionLabelLengthRule rule = new StrictSpendLimitExceptionLabelLengthRule(1000);
        StrictSpendLimitException item = StrictSpendLimitExceptions.newStrictSpendLimitException("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
