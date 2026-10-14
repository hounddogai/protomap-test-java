package com.acme.finance.fpna.driver.driveragreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedDriverAgreementRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        CappedDriverAgreementRequiredTitleRule rule = new CappedDriverAgreementRequiredTitleRule("capped driver agreement needs this field");
        CappedDriverAgreement item = CappedDriverAgreements.newCappedDriverAgreement("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
