package com.acme.finance.closeops.consolidation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationRollupRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        ConsolidationRollupRequiredLocaleRule rule = new ConsolidationRollupRequiredLocaleRule("consolidation rollup needs a value");
        ConsolidationRollup item = ConsolidationRollups.newConsolidationRollup("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
