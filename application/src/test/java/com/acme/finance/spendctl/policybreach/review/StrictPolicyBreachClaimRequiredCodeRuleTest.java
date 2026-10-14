package com.acme.finance.spendctl.policybreach.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictPolicyBreachClaimRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictPolicyBreachClaimRequiredCodeRule rule = new StrictPolicyBreachClaimRequiredCodeRule("strict policy breach claim needs an entry");
        StrictPolicyBreachClaim item = StrictPolicyBreachClaims.newStrictPolicyBreachClaim("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
