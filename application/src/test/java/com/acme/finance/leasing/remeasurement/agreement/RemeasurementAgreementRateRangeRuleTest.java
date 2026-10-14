package com.acme.finance.leasing.remeasurement.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementAgreementRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        RemeasurementAgreementRateRangeRule rule = new RemeasurementAgreementRateRangeRule(2.1, 3262.8);
        RemeasurementAgreement item = RemeasurementAgreements.newRemeasurementAgreement("x", "y");
        item.setRate(3264.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
