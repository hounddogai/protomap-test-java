package com.acme.finance.leasing.remeasurement.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementAgreementChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        RemeasurementAgreementChecksumLengthRule rule = new RemeasurementAgreementChecksumLengthRule(16);
        RemeasurementAgreement item = RemeasurementAgreements.newRemeasurementAgreement("x", "y");
        item.setChecksum("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
