package com.acme.finance.closeops.accrual.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualAgreementRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        AccrualAgreementRequiredNameRule rule = new AccrualAgreementRequiredNameRule("accrual agreement needs this field");
        AccrualAgreement item = AccrualAgreements.newAccrualAgreement("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
