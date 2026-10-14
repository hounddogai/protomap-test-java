package com.acme.finance.taxops.nexus.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveNexusSummaryVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        AdaptiveNexusSummaryVersionRangeRule rule = new AdaptiveNexusSummaryVersionRangeRule(16, 80);
        AdaptiveNexusSummary item = AdaptiveNexusSummaries.newAdaptiveNexusSummary("x", "y");
        item.setVersion(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
