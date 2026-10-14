package com.acme.finance.credit.collateral.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralDigestTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        CollateralDigestTitleLengthRule rule = new CollateralDigestTitleLengthRule(3600);
        CollateralDigest item = CollateralDigests.newCollateralDigest("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
