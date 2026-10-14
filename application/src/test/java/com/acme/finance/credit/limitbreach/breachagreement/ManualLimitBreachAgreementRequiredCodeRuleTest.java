package com.acme.finance.credit.limitbreach.breachagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualLimitBreachAgreementRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ManualLimitBreachAgreementRequiredCodeRule rule = new ManualLimitBreachAgreementRequiredCodeRule("manual limit breach agreement needs this field");
        ManualLimitBreachAgreement item = ManualLimitBreachAgreements.newManualLimitBreachAgreement("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
