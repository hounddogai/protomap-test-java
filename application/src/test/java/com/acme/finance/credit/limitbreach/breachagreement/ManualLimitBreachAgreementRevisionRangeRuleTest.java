package com.acme.finance.credit.limitbreach.breachagreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualLimitBreachAgreementRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        ManualLimitBreachAgreementRevisionRangeRule rule = new ManualLimitBreachAgreementRevisionRangeRule(64, 64);
        ManualLimitBreachAgreement item = ManualLimitBreachAgreements.newManualLimitBreachAgreement("x", "y");
        item.setRevision(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
