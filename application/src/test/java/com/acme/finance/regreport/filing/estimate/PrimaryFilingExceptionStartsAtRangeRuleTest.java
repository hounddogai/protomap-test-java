package com.acme.finance.regreport.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryFilingExceptionStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        PrimaryFilingExceptionStartsAtRangeRule rule = new PrimaryFilingExceptionStartsAtRangeRule(80, 1000);
        PrimaryFilingException item = PrimaryFilingExceptions.newPrimaryFilingException("x", "y");
        item.setStartsAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
