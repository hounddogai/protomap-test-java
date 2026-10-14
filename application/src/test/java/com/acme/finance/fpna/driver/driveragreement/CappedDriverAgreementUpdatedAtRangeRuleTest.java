package com.acme.finance.fpna.driver.driveragreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedDriverAgreementUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        CappedDriverAgreementUpdatedAtRangeRule rule = new CappedDriverAgreementUpdatedAtRangeRule(3600, 86400);
        CappedDriverAgreement item = CappedDriverAgreements.newCappedDriverAgreement("x", "y");
        item.setUpdatedAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
