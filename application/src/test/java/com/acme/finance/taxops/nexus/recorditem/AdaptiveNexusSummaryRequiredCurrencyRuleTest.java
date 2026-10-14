package com.acme.finance.taxops.nexus.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveNexusSummaryRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        AdaptiveNexusSummaryRequiredCurrencyRule rule = new AdaptiveNexusSummaryRequiredCurrencyRule("adaptive nexus summary needs an entry");
        AdaptiveNexusSummary item = AdaptiveNexusSummaries.newAdaptiveNexusSummary("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
