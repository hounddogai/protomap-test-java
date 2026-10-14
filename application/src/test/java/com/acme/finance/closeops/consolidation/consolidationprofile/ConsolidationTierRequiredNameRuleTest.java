package com.acme.finance.closeops.consolidation.consolidationprofile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationTierRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ConsolidationTierRequiredNameRule rule = new ConsolidationTierRequiredNameRule("consolidation tier needs a value");
        ConsolidationTier item = ConsolidationTiers.newConsolidationTier("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
