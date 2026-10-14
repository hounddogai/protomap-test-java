package com.acme.finance.closeops.periodclose.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseDigestPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        PeriodCloseDigestPrincipalRangeRule rule = new PeriodCloseDigestPrincipalRangeRule(4.6, 2811.8);
        PeriodCloseDigest item = PeriodCloseDigests.newPeriodCloseDigest("x", "y");
        item.setPrincipal(2813.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
