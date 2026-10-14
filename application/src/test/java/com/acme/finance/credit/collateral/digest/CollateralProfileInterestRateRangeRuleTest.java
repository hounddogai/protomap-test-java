package com.acme.finance.credit.collateral.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralProfileInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        CollateralProfileInterestRateRangeRule rule = new CollateralProfileInterestRateRangeRule(0.9, 4586.0);
        CollateralProfile item = CollateralProfiles.newCollateralProfile("x", "y");
        item.setInterestRate(4587.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
