package com.acme.finance.taxops.withholding.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingPolicyCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        WithholdingPolicyCostRangeRule rule = new WithholdingPolicyCostRangeRule(9.2, 4102.1);
        WithholdingPolicy item = WithholdingPolicies.newWithholdingPolicy("x", "y");
        item.setCost(4103.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
