package com.acme.finance.investor.fund.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundPreferenceCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FundPreferenceCodeLengthRule rule = new FundPreferenceCodeLengthRule(80);
        FundPreference item = FundPreferences.newFundPreference("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
