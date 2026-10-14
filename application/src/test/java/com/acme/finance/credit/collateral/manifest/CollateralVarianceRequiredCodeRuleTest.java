package com.acme.finance.credit.collateral.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralVarianceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CollateralVarianceRequiredCodeRule rule = new CollateralVarianceRequiredCodeRule("collateral variance needs a value");
        CollateralVariance item = CollateralVariances.newCollateralVariance("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
