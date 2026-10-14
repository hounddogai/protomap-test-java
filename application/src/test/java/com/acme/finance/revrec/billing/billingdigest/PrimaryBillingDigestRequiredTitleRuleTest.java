package com.acme.finance.revrec.billing.billingdigest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryBillingDigestRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PrimaryBillingDigestRequiredTitleRule rule = new PrimaryBillingDigestRequiredTitleRule("primary billing digest needs a value");
        PrimaryBillingDigest item = PrimaryBillingDigests.newPrimaryBillingDigest("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
