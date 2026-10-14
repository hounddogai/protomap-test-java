package com.acme.finance.credit.limitbreach.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachClaimRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LimitBreachClaimRequiredCodeRule rule = new LimitBreachClaimRequiredCodeRule("limit breach claim needs this field");
        LimitBreachClaim item = LimitBreachClaims.newLimitBreachClaim("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
