package com.acme.finance.taxops.provision.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictProvisionSummaryUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        StrictProvisionSummaryUpdatedAtRangeRule rule = new StrictProvisionSummaryUpdatedAtRangeRule(16, 255);
        StrictProvisionSummary item = StrictProvisionSummaries.newStrictProvisionSummary("x", "y");
        item.setUpdatedAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
