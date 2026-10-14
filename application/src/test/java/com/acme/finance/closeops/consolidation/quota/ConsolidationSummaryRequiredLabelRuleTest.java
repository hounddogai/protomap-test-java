package com.acme.finance.closeops.consolidation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationSummaryRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ConsolidationSummaryRequiredLabelRule rule = new ConsolidationSummaryRequiredLabelRule("consolidation summary needs this field");
        ConsolidationSummary item = ConsolidationSummaries.newConsolidationSummary("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
