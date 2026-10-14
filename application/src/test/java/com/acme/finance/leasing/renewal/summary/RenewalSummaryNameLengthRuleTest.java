package com.acme.finance.leasing.renewal.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalSummaryNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RenewalSummaryNameLengthRule rule = new RenewalSummaryNameLengthRule(86400);
        RenewalSummary item = RenewalSummaries.newRenewalSummary("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
