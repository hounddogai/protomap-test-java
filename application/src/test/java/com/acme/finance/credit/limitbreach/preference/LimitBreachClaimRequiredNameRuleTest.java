package com.acme.finance.credit.limitbreach.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachClaimRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        LimitBreachClaimRequiredNameRule rule = new LimitBreachClaimRequiredNameRule("limit breach claim needs this field");
        LimitBreachClaim item = LimitBreachClaims.newLimitBreachClaim("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
