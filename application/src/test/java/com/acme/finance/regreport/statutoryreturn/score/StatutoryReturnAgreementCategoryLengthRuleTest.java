package com.acme.finance.regreport.statutoryreturn.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnAgreementCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        StatutoryReturnAgreementCategoryLengthRule rule = new StatutoryReturnAgreementCategoryLengthRule(1000);
        StatutoryReturnAgreement item = StatutoryReturnAgreements.newStatutoryReturnAgreement("x", "y");
        item.setCategory("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
