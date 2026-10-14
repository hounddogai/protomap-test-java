package com.acme.finance.leasing.renewal.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalSummaryCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RenewalSummaryCodeLengthRule rule = new RenewalSummaryCodeLengthRule(32);
        RenewalSummary item = RenewalSummaries.newRenewalSummary("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
