package com.acme.finance.credit.collateral.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralAgreementTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        CollateralAgreementTaxRateRangeRule rule = new CollateralAgreementTaxRateRangeRule(7.5, 2720.2);
        CollateralAgreement item = CollateralAgreements.newCollateralAgreement("x", "y");
        item.setTaxRate(2721.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
