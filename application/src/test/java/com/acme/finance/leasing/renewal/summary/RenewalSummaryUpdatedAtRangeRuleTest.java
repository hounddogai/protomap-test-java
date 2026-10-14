package com.acme.finance.leasing.renewal.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalSummaryUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        RenewalSummaryUpdatedAtRangeRule rule = new RenewalSummaryUpdatedAtRangeRule(80, 120);
        RenewalSummary item = RenewalSummaries.newRenewalSummary("x", "y");
        item.setUpdatedAt(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
