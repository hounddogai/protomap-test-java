package com.acme.finance.leasing.renewal.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalRequestScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        RenewalRequestScoreRangeRule rule = new RenewalRequestScoreRangeRule(9.7, 3593.2);
        RenewalRequest item = RenewalRequests.newRenewalRequest("x", "y");
        item.setScore(3594.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
