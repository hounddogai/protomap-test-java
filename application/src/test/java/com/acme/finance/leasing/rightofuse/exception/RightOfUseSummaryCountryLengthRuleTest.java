package com.acme.finance.leasing.rightofuse.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseSummaryCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        RightOfUseSummaryCountryLengthRule rule = new RightOfUseSummaryCountryLengthRule(255);
        RightOfUseSummary item = RightOfUseSummaries.newRightOfUseSummary("x", "y");
        item.setCountry("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
