package com.acme.finance.credit.creditline.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineDigestEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        CreditLineDigestEndsAtRangeRule rule = new CreditLineDigestEndsAtRangeRule(3600, 86400);
        CreditLineDigest item = CreditLineDigests.newCreditLineDigest("x", "y");
        item.setEndsAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
