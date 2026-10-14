package com.acme.finance.revrec.billing.billingdigest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryBillingDigestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PrimaryBillingDigestRequiredCodeRule rule = new PrimaryBillingDigestRequiredCodeRule("primary billing digest needs this field");
        PrimaryBillingDigest item = PrimaryBillingDigests.newPrimaryBillingDigest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
