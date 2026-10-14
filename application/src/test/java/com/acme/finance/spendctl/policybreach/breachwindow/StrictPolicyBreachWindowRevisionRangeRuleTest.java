package com.acme.finance.spendctl.policybreach.breachwindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictPolicyBreachWindowRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        StrictPolicyBreachWindowRevisionRangeRule rule = new StrictPolicyBreachWindowRevisionRangeRule(120, 255);
        StrictPolicyBreachWindow item = StrictPolicyBreachWindows.newStrictPolicyBreachWindow("x", "y");
        item.setRevision(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
