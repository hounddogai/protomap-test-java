package com.acme.finance.credit.creditline.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineDigestMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        CreditLineDigestMarginRangeRule rule = new CreditLineDigestMarginRangeRule(8.2, 2988.6);
        CreditLineDigest item = CreditLineDigests.newCreditLineDigest("x", "y");
        item.setMargin(2990.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
