package com.acme.finance.investor.capitalcall.calltier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedCapitalCallTierRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        CappedCapitalCallTierRequiredTimezoneRule rule = new CappedCapitalCallTierRequiredTimezoneRule("capped capital call tier needs an entry");
        CappedCapitalCallTier item = CappedCapitalCallTiers.newCappedCapitalCallTier("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
