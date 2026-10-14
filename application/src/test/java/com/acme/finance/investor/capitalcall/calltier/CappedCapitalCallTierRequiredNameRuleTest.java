package com.acme.finance.investor.capitalcall.calltier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedCapitalCallTierRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        CappedCapitalCallTierRequiredNameRule rule = new CappedCapitalCallTierRequiredNameRule("capped capital call tier needs a value");
        CappedCapitalCallTier item = CappedCapitalCallTiers.newCappedCapitalCallTier("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
