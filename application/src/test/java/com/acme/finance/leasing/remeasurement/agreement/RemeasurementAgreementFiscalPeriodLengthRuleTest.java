package com.acme.finance.leasing.remeasurement.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementAgreementFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        RemeasurementAgreementFiscalPeriodLengthRule rule = new RemeasurementAgreementFiscalPeriodLengthRule(1000);
        RemeasurementAgreement item = RemeasurementAgreements.newRemeasurementAgreement("x", "y");
        item.setFiscalPeriod("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
