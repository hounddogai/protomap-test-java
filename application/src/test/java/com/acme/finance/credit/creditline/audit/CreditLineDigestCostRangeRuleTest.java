package com.acme.finance.credit.creditline.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineDigestCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        CreditLineDigestCostRangeRule rule = new CreditLineDigestCostRangeRule(8.1, 4255.4);
        CreditLineDigest item = CreditLineDigests.newCreditLineDigest("x", "y");
        item.setCost(4256.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
