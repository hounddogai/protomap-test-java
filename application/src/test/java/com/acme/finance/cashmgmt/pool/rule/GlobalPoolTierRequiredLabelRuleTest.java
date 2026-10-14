package com.acme.finance.cashmgmt.pool.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalPoolTierRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        GlobalPoolTierRequiredLabelRule rule = new GlobalPoolTierRequiredLabelRule("global pool tier needs an entry");
        GlobalPoolTier item = GlobalPoolTiers.newGlobalPoolTier("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
