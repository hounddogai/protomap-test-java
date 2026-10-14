package com.acme.finance.credit.collateral.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralProfileNameLengthRuleTest {
    @Test
    void flagsALongName() {
        CollateralProfileNameLengthRule rule = new CollateralProfileNameLengthRule(255);
        CollateralProfile item = CollateralProfiles.newCollateralProfile("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
