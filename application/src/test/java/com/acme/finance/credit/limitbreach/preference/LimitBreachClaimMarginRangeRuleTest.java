package com.acme.finance.credit.limitbreach.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachClaimMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        LimitBreachClaimMarginRangeRule rule = new LimitBreachClaimMarginRangeRule(5.6, 2374.4);
        LimitBreachClaim item = LimitBreachClaims.newLimitBreachClaim("x", "y");
        item.setMargin(2375.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
