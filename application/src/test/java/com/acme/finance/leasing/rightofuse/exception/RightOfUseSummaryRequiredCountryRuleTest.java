package com.acme.finance.leasing.rightofuse.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseSummaryRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        RightOfUseSummaryRequiredCountryRule rule = new RightOfUseSummaryRequiredCountryRule("right of use summary needs this field");
        RightOfUseSummary item = RightOfUseSummaries.newRightOfUseSummary("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
