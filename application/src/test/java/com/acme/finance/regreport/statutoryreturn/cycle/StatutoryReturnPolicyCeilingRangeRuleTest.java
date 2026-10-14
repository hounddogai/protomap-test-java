package com.acme.finance.regreport.statutoryreturn.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnPolicyCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        StatutoryReturnPolicyCeilingRangeRule rule = new StatutoryReturnPolicyCeilingRangeRule(5.4, 3976.5);
        StatutoryReturnPolicy item = StatutoryReturnPolicies.newStatutoryReturnPolicy("x", "y");
        item.setCeiling(3978.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
