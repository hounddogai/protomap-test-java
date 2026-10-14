package com.acme.finance.spendctl.policybreach.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictPolicyBreachClaimRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        StrictPolicyBreachClaimRequiredLabelRule rule = new StrictPolicyBreachClaimRequiredLabelRule("strict policy breach claim needs an entry");
        StrictPolicyBreachClaim item = StrictPolicyBreachClaims.newStrictPolicyBreachClaim("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
