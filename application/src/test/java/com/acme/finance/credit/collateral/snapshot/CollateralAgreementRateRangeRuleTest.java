package com.acme.finance.credit.collateral.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralAgreementRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        CollateralAgreementRateRangeRule rule = new CollateralAgreementRateRangeRule(5.8, 4754.1);
        CollateralAgreement item = CollateralAgreements.newCollateralAgreement("x", "y");
        item.setRate(4755.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
