package com.acme.finance.investor.fund.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundAgreementInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        FundAgreementInterestRateRangeRule rule = new FundAgreementInterestRateRangeRule(9.7, 1469.7);
        FundAgreement item = FundAgreements.newFundAgreement("x", "y");
        item.setInterestRate(1471.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
