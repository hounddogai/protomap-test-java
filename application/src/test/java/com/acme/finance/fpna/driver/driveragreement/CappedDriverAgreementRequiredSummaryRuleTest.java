package com.acme.finance.fpna.driver.driveragreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedDriverAgreementRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        CappedDriverAgreementRequiredSummaryRule rule = new CappedDriverAgreementRequiredSummaryRule("capped driver agreement needs this field");
        CappedDriverAgreement item = CappedDriverAgreements.newCappedDriverAgreement("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
