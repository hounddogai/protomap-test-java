package com.acme.finance.fpna.driver.driveragreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedDriverAgreementRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        CappedDriverAgreementRequiredExternalRefRule rule = new CappedDriverAgreementRequiredExternalRefRule("capped driver agreement needs this field");
        CappedDriverAgreement item = CappedDriverAgreements.newCappedDriverAgreement("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
