package com.acme.finance.fpna.variance.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalVarianceAgreementMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        RegionalVarianceAgreementMinimumRangeRule rule = new RegionalVarianceAgreementMinimumRangeRule(9.1, 1138.2);
        RegionalVarianceAgreement item = RegionalVarianceAgreements.newRegionalVarianceAgreement("x", "y");
        item.setMinimum(1139.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
