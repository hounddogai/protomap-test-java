package com.acme.finance.investor.fund.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundPreferenceRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        FundPreferenceRequiredLedgerCodeRule rule = new FundPreferenceRequiredLedgerCodeRule("fund preference needs a value");
        FundPreference item = FundPreferences.newFundPreference("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
