package com.acme.finance.leasing.remeasurement.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementAgreementRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        RemeasurementAgreementRequiredFiscalPeriodRule rule = new RemeasurementAgreementRequiredFiscalPeriodRule("remeasurement agreement needs a value");
        RemeasurementAgreement item = RemeasurementAgreements.newRemeasurementAgreement("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
