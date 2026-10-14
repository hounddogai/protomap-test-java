package com.acme.finance.credit.collateral.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralAgreementRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CollateralAgreementRequiredCodeRule rule = new CollateralAgreementRequiredCodeRule("collateral agreement needs a value");
        CollateralAgreement item = CollateralAgreements.newCollateralAgreement("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
