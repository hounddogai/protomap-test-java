package com.acme.finance.leasing.renewal.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalSummaryRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RenewalSummaryRequiredCodeRule rule = new RenewalSummaryRequiredCodeRule("renewal summary needs a value");
        RenewalSummary item = RenewalSummaries.newRenewalSummary("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
