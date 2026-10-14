package com.acme.finance.leasing.remeasurement.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementAgreementRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RemeasurementAgreementRequiredCodeRule rule = new RemeasurementAgreementRequiredCodeRule("remeasurement agreement needs an entry");
        RemeasurementAgreement item = RemeasurementAgreements.newRemeasurementAgreement("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
