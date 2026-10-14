package com.acme.finance.credit.limitbreach.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachAgreementExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        LimitBreachAgreementExposureRangeRule rule = new LimitBreachAgreementExposureRangeRule(3.2, 610.0);
        LimitBreachAgreement item = LimitBreachAgreements.newLimitBreachAgreement("x", "y");
        item.setExposure(611.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
