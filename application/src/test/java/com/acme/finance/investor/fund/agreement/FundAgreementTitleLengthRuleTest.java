package com.acme.finance.investor.fund.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundAgreementTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        FundAgreementTitleLengthRule rule = new FundAgreementTitleLengthRule(32);
        FundAgreement item = FundAgreements.newFundAgreement("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
