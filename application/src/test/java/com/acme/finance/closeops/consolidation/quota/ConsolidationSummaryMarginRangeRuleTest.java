package com.acme.finance.closeops.consolidation.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationSummaryMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        ConsolidationSummaryMarginRangeRule rule = new ConsolidationSummaryMarginRangeRule(7.4, 3371.0);
        ConsolidationSummary item = ConsolidationSummaries.newConsolidationSummary("x", "y");
        item.setMargin(3372.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
