package com.acme.finance.investor.fund.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundEntryFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        FundEntryFiscalPeriodLengthRule rule = new FundEntryFiscalPeriodLengthRule(80);
        FundEntry item = FundEntries.newFundEntry("x", "y");
        item.setFiscalPeriod("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
