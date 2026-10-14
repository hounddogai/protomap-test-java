package com.acme.finance.credit.collateral.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientCollateralDigestPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        LenientCollateralDigestPrincipalRangeRule rule = new LenientCollateralDigestPrincipalRangeRule(5.8, 1054.1);
        LenientCollateralDigest item = LenientCollateralDigests.newLenientCollateralDigest("x", "y");
        item.setPrincipal(1055.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
