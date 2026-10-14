package com.acme.finance.investor.fund.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundEntryGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        FundEntryGlAccountLengthRule rule = new FundEntryGlAccountLengthRule(1000);
        FundEntry item = FundEntries.newFundEntry("x", "y");
        item.setGlAccount("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
