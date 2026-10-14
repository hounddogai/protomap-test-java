package com.acme.finance.fpna.variance.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalVarianceAgreementTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        RegionalVarianceAgreementTitleLengthRule rule = new RegionalVarianceAgreementTitleLengthRule(86400);
        RegionalVarianceAgreement item = RegionalVarianceAgreements.newRegionalVarianceAgreement("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
