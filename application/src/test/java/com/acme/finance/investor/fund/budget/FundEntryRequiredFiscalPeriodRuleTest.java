package com.acme.finance.investor.fund.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundEntryRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        FundEntryRequiredFiscalPeriodRule rule = new FundEntryRequiredFiscalPeriodRule("fund entry needs this field");
        FundEntry item = FundEntries.newFundEntry("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
