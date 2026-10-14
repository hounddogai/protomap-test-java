package com.acme.finance.spendctl.policybreach.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedPolicyBreachClaimCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        CappedPolicyBreachClaimCurrencyLengthRule rule = new CappedPolicyBreachClaimCurrencyLengthRule(80);
        CappedPolicyBreachClaim item = CappedPolicyBreachClaims.newCappedPolicyBreachClaim("x", "y");
        item.setCurrency("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
