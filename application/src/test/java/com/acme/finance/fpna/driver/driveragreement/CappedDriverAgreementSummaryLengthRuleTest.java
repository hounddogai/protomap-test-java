package com.acme.finance.fpna.driver.driveragreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedDriverAgreementSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        CappedDriverAgreementSummaryLengthRule rule = new CappedDriverAgreementSummaryLengthRule(16);
        CappedDriverAgreement item = CappedDriverAgreements.newCappedDriverAgreement("x", "y");
        item.setSummary("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
