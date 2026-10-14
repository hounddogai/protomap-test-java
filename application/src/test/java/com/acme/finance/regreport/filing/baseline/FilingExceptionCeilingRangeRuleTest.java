package com.acme.finance.regreport.filing.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingExceptionCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        FilingExceptionCeilingRangeRule rule = new FilingExceptionCeilingRangeRule(1.4, 4302.2);
        FilingException item = FilingExceptions.newFilingException("x", "y");
        item.setCeiling(4303.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
