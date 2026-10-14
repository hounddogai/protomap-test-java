package com.acme.finance.spendctl.policybreach.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedPolicyBreachClaimRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CappedPolicyBreachClaimRequiredCodeRule rule = new CappedPolicyBreachClaimRequiredCodeRule("capped policy breach claim needs a value");
        CappedPolicyBreachClaim item = CappedPolicyBreachClaims.newCappedPolicyBreachClaim("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
