package com.acme.finance.credit.creditline.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineExceptionRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CreditLineExceptionRequiredCodeRule rule = new CreditLineExceptionRequiredCodeRule("credit line exception needs this field");
        CreditLineException item = CreditLineExceptions.newCreditLineException("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
