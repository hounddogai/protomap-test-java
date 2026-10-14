package com.acme.finance.investor.fund.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundRequestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FundRequestRequiredCodeRule rule = new FundRequestRequiredCodeRule("fund request needs this field");
        FundRequest item = FundRequests.newFundRequest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
