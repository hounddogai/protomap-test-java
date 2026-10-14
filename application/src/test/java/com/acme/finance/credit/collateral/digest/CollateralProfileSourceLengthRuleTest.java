package com.acme.finance.credit.collateral.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralProfileSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        CollateralProfileSourceLengthRule rule = new CollateralProfileSourceLengthRule(255);
        CollateralProfile item = CollateralProfiles.newCollateralProfile("x", "y");
        item.setSource("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
