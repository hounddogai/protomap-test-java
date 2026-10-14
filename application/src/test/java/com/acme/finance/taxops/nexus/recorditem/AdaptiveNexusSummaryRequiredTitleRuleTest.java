package com.acme.finance.taxops.nexus.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveNexusSummaryRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        AdaptiveNexusSummaryRequiredTitleRule rule = new AdaptiveNexusSummaryRequiredTitleRule("adaptive nexus summary needs a value");
        AdaptiveNexusSummary item = AdaptiveNexusSummaries.newAdaptiveNexusSummary("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
