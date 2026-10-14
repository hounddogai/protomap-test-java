package com.acme.finance.credit.covenant.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantRulePrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        CovenantRulePrincipalRangeRule rule = new CovenantRulePrincipalRangeRule(9.3, 3324.0);
        CovenantRule item = CovenantRules.newCovenantRule("x", "y");
        item.setPrincipal(3325.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
