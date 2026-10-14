package com.acme.finance.investor.fund.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundAgreementCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FundAgreementCodeLengthRule rule = new FundAgreementCodeLengthRule(80);
        FundAgreement item = FundAgreements.newFundAgreement("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
