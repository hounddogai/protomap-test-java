package com.acme.finance.regreport.statutoryreturn.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnDigestEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        StatutoryReturnDigestEndsAtRangeRule rule = new StatutoryReturnDigestEndsAtRangeRule(16, 32);
        StatutoryReturnDigest item = StatutoryReturnDigests.newStatutoryReturnDigest("x", "y");
        item.setEndsAt(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
