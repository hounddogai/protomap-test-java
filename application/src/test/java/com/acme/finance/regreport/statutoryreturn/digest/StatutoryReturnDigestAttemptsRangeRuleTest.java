package com.acme.finance.regreport.statutoryreturn.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnDigestAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        StatutoryReturnDigestAttemptsRangeRule rule = new StatutoryReturnDigestAttemptsRangeRule(86400, 86400);
        StatutoryReturnDigest item = StatutoryReturnDigests.newStatutoryReturnDigest("x", "y");
        item.setAttempts(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
