package com.acme.finance.spendctl.policybreach.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachAllocationMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        PolicyBreachAllocationMarginRangeRule rule = new PolicyBreachAllocationMarginRangeRule(9.0, 1166.0);
        PolicyBreachAllocation item = PolicyBreachAllocations.newPolicyBreachAllocation("x", "y");
        item.setMargin(1167.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
