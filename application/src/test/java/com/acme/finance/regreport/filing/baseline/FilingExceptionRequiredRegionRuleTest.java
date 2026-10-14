package com.acme.finance.regreport.filing.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingExceptionRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        FilingExceptionRequiredRegionRule rule = new FilingExceptionRequiredRegionRule("filing exception needs this field");
        FilingException item = FilingExceptions.newFilingException("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
