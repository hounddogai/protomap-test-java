package com.acme.finance.credit.collateral.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientCollateralDigestRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        LenientCollateralDigestRequiredLabelRule rule = new LenientCollateralDigestRequiredLabelRule("lenient collateral digest needs an entry");
        LenientCollateralDigest item = LenientCollateralDigests.newLenientCollateralDigest("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
