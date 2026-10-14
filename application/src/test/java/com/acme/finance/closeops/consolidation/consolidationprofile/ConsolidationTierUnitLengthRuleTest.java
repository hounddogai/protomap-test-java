package com.acme.finance.closeops.consolidation.consolidationprofile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationTierUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        ConsolidationTierUnitLengthRule rule = new ConsolidationTierUnitLengthRule(16);
        ConsolidationTier item = ConsolidationTiers.newConsolidationTier("x", "y");
        item.setUnit("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
