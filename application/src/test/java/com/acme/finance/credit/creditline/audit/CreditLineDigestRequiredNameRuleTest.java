package com.acme.finance.credit.creditline.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineDigestRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        CreditLineDigestRequiredNameRule rule = new CreditLineDigestRequiredNameRule("credit line digest needs an entry");
        CreditLineDigest item = CreditLineDigests.newCreditLineDigest("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
