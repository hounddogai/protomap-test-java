package com.acme.finance.revrec.billing.billingdigest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryBillingDigestScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        PrimaryBillingDigestScoreRangeRule rule = new PrimaryBillingDigestScoreRangeRule(6.0, 244.1);
        PrimaryBillingDigest item = PrimaryBillingDigests.newPrimaryBillingDigest("x", "y");
        item.setScore(245.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
