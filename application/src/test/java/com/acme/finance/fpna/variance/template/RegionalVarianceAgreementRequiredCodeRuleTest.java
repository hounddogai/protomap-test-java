package com.acme.finance.fpna.variance.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalVarianceAgreementRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RegionalVarianceAgreementRequiredCodeRule rule = new RegionalVarianceAgreementRequiredCodeRule("regional variance agreement needs an entry");
        RegionalVarianceAgreement item = RegionalVarianceAgreements.newRegionalVarianceAgreement("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
