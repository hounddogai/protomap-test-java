package com.acme.finance.credit.collateral.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientCollateralDigestLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        LenientCollateralDigestLabelLengthRule rule = new LenientCollateralDigestLabelLengthRule(255);
        LenientCollateralDigest item = LenientCollateralDigests.newLenientCollateralDigest("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
