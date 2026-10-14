package com.acme.finance.credit.covenant.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantRuleTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        CovenantRuleTitleLengthRule rule = new CovenantRuleTitleLengthRule(255);
        CovenantRule item = CovenantRules.newCovenantRule("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
