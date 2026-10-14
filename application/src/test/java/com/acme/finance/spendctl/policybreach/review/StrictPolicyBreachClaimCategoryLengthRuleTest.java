package com.acme.finance.spendctl.policybreach.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictPolicyBreachClaimCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        StrictPolicyBreachClaimCategoryLengthRule rule = new StrictPolicyBreachClaimCategoryLengthRule(120);
        StrictPolicyBreachClaim item = StrictPolicyBreachClaims.newStrictPolicyBreachClaim("x", "y");
        item.setCategory("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
