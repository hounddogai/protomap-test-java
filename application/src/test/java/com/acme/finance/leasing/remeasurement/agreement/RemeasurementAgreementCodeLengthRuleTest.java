package com.acme.finance.leasing.remeasurement.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementAgreementCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RemeasurementAgreementCodeLengthRule rule = new RemeasurementAgreementCodeLengthRule(120);
        RemeasurementAgreement item = RemeasurementAgreements.newRemeasurementAgreement("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
