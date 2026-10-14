package com.acme.finance.taxops.taxreturn.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictTaxReturnPolicyPriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        StrictTaxReturnPolicyPriorityRangeRule rule = new StrictTaxReturnPolicyPriorityRangeRule(32, 255);
        StrictTaxReturnPolicy item = StrictTaxReturnPolicies.newStrictTaxReturnPolicy("x", "y");
        item.setPriority(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
