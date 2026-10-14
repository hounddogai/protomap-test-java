package com.acme.finance.closeops.consolidation.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationSummaryCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        ConsolidationSummaryCreatedAtRangeRule rule = new ConsolidationSummaryCreatedAtRangeRule(3600, 86400);
        ConsolidationSummary item = ConsolidationSummaries.newConsolidationSummary("x", "y");
        item.setCreatedAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
