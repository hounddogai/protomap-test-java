package com.acme.finance.revrec.billing.billingdigest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryBillingDigestTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PrimaryBillingDigestTitleLengthRule rule = new PrimaryBillingDigestTitleLengthRule(3600);
        PrimaryBillingDigest item = PrimaryBillingDigests.newPrimaryBillingDigest("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
