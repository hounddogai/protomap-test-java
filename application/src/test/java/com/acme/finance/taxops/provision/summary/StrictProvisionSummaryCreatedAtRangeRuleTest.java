package com.acme.finance.taxops.provision.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictProvisionSummaryCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        StrictProvisionSummaryCreatedAtRangeRule rule = new StrictProvisionSummaryCreatedAtRangeRule(64, 1000);
        StrictProvisionSummary item = StrictProvisionSummaries.newStrictProvisionSummary("x", "y");
        item.setCreatedAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
