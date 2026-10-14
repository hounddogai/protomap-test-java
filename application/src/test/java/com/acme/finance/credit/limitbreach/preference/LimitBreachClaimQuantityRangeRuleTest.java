package com.acme.finance.credit.limitbreach.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachClaimQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        LimitBreachClaimQuantityRangeRule rule = new LimitBreachClaimQuantityRangeRule(32, 1000);
        LimitBreachClaim item = LimitBreachClaims.newLimitBreachClaim("x", "y");
        item.setQuantity(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
