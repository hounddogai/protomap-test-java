package com.acme.finance.regreport.statutoryreturn.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnPolicyMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        StatutoryReturnPolicyMarginRangeRule rule = new StatutoryReturnPolicyMarginRangeRule(0.5, 3740.6);
        StatutoryReturnPolicy item = StatutoryReturnPolicies.newStatutoryReturnPolicy("x", "y");
        item.setMargin(3742.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
