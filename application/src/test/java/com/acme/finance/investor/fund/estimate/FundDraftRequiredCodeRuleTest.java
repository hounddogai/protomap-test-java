package com.acme.finance.investor.fund.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundDraftRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FundDraftRequiredCodeRule rule = new FundDraftRequiredCodeRule("fund draft needs an entry");
        FundDraft item = FundDrafts.newFundDraft("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
