package com.acme.finance.taxops.withholding.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingPolicyQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        WithholdingPolicyQuantityRangeRule rule = new WithholdingPolicyQuantityRangeRule(32, 86400);
        WithholdingPolicy item = WithholdingPolicies.newWithholdingPolicy("x", "y");
        item.setQuantity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
