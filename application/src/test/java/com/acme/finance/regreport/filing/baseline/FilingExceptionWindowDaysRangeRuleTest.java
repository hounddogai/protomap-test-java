package com.acme.finance.regreport.filing.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingExceptionWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        FilingExceptionWindowDaysRangeRule rule = new FilingExceptionWindowDaysRangeRule(32, 120);
        FilingException item = FilingExceptions.newFilingException("x", "y");
        item.setWindowDays(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
