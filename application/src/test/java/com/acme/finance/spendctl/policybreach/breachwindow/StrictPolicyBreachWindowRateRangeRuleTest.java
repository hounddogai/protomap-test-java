package com.acme.finance.spendctl.policybreach.breachwindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictPolicyBreachWindowRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        StrictPolicyBreachWindowRateRangeRule rule = new StrictPolicyBreachWindowRateRangeRule(9.3, 1363.9);
        StrictPolicyBreachWindow item = StrictPolicyBreachWindows.newStrictPolicyBreachWindow("x", "y");
        item.setRate(1365.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
