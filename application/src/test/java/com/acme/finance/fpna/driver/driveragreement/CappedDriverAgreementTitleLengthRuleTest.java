package com.acme.finance.fpna.driver.driveragreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedDriverAgreementTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        CappedDriverAgreementTitleLengthRule rule = new CappedDriverAgreementTitleLengthRule(86400);
        CappedDriverAgreement item = CappedDriverAgreements.newCappedDriverAgreement("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
