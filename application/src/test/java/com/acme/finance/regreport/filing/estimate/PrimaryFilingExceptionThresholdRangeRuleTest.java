package com.acme.finance.regreport.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryFilingExceptionThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        PrimaryFilingExceptionThresholdRangeRule rule = new PrimaryFilingExceptionThresholdRangeRule(6.1, 813.9);
        PrimaryFilingException item = PrimaryFilingExceptions.newPrimaryFilingException("x", "y");
        item.setThreshold(815.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
