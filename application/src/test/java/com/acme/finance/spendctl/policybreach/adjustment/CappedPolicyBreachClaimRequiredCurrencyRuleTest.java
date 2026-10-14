package com.acme.finance.spendctl.policybreach.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedPolicyBreachClaimRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        CappedPolicyBreachClaimRequiredCurrencyRule rule = new CappedPolicyBreachClaimRequiredCurrencyRule("capped policy breach claim needs a value");
        CappedPolicyBreachClaim item = CappedPolicyBreachClaims.newCappedPolicyBreachClaim("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
