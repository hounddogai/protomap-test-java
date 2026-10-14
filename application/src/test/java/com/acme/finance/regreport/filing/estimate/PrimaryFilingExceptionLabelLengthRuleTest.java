package com.acme.finance.regreport.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryFilingExceptionLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PrimaryFilingExceptionLabelLengthRule rule = new PrimaryFilingExceptionLabelLengthRule(255);
        PrimaryFilingException item = PrimaryFilingExceptions.newPrimaryFilingException("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
