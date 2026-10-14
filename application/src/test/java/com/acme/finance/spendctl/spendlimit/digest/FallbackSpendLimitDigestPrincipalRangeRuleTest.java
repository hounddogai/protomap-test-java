package com.acme.finance.spendctl.spendlimit.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackSpendLimitDigestPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        FallbackSpendLimitDigestPrincipalRangeRule rule = new FallbackSpendLimitDigestPrincipalRangeRule(8.5, 2522.6);
        FallbackSpendLimitDigest item = FallbackSpendLimitDigests.newFallbackSpendLimitDigest("x", "y");
        item.setPrincipal(2524.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
