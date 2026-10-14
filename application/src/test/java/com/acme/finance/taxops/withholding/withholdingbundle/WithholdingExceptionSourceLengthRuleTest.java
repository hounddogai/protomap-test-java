package com.acme.finance.taxops.withholding.withholdingbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingExceptionSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        WithholdingExceptionSourceLengthRule rule = new WithholdingExceptionSourceLengthRule(1000);
        WithholdingException item = WithholdingExceptions.newWithholdingException("x", "y");
        item.setSource("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
