package com.acme.finance.credit.creditline.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineExceptionCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CreditLineExceptionCodeLengthRule rule = new CreditLineExceptionCodeLengthRule(1000);
        CreditLineException item = CreditLineExceptions.newCreditLineException("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
