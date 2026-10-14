package com.acme.finance.regreport.statutoryreturn.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientStatutoryReturnAgreementQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        LenientStatutoryReturnAgreementQuantityRangeRule rule = new LenientStatutoryReturnAgreementQuantityRangeRule(1000, 3600);
        LenientStatutoryReturnAgreement item = LenientStatutoryReturnAgreements.newLenientStatutoryReturnAgreement("x", "y");
        item.setQuantity(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
