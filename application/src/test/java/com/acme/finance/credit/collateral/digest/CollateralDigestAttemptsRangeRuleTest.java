package com.acme.finance.credit.collateral.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralDigestAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        CollateralDigestAttemptsRangeRule rule = new CollateralDigestAttemptsRangeRule(1000, 3600);
        CollateralDigest item = CollateralDigests.newCollateralDigest("x", "y");
        item.setAttempts(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
