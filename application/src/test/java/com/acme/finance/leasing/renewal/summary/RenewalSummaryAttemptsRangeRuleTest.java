package com.acme.finance.leasing.renewal.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalSummaryAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        RenewalSummaryAttemptsRangeRule rule = new RenewalSummaryAttemptsRangeRule(64, 255);
        RenewalSummary item = RenewalSummaries.newRenewalSummary("x", "y");
        item.setAttempts(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
