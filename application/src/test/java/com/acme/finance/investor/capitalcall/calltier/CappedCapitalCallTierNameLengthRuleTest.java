package com.acme.finance.investor.capitalcall.calltier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedCapitalCallTierNameLengthRuleTest {
    @Test
    void flagsALongName() {
        CappedCapitalCallTierNameLengthRule rule = new CappedCapitalCallTierNameLengthRule(80);
        CappedCapitalCallTier item = CappedCapitalCallTiers.newCappedCapitalCallTier("x", "y");
        item.setName("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
