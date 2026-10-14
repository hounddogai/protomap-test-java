package com.acme.finance.credit.collateral.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralAgreementTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        CollateralAgreementTenorDaysRangeRule rule = new CollateralAgreementTenorDaysRangeRule(64, 120);
        CollateralAgreement item = CollateralAgreements.newCollateralAgreement("x", "y");
        item.setTenorDays(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
