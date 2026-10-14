package com.acme.finance.cashmgmt.pool.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalPoolTierRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        GlobalPoolTierRequiredCounterpartyRule rule = new GlobalPoolTierRequiredCounterpartyRule("global pool tier needs an entry");
        GlobalPoolTier item = GlobalPoolTiers.newGlobalPoolTier("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
