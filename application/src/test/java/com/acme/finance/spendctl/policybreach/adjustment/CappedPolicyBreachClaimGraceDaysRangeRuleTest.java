package com.acme.finance.spendctl.policybreach.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedPolicyBreachClaimGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        CappedPolicyBreachClaimGraceDaysRangeRule rule = new CappedPolicyBreachClaimGraceDaysRangeRule(32, 1000);
        CappedPolicyBreachClaim item = CappedPolicyBreachClaims.newCappedPolicyBreachClaim("x", "y");
        item.setGraceDays(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
