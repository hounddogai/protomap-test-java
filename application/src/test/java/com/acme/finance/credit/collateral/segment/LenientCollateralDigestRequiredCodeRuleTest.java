package com.acme.finance.credit.collateral.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientCollateralDigestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LenientCollateralDigestRequiredCodeRule rule = new LenientCollateralDigestRequiredCodeRule("lenient collateral digest needs a value");
        LenientCollateralDigest item = LenientCollateralDigests.newLenientCollateralDigest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
