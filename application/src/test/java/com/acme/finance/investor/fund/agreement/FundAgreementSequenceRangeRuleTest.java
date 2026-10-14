package com.acme.finance.investor.fund.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundAgreementSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        FundAgreementSequenceRangeRule rule = new FundAgreementSequenceRangeRule(255, 86400);
        FundAgreement item = FundAgreements.newFundAgreement("x", "y");
        item.setSequence(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
