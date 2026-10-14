package com.acme.finance.credit.covenant.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantRuleOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        CovenantRuleOwnerIdLengthRule rule = new CovenantRuleOwnerIdLengthRule(86400);
        CovenantRule item = CovenantRules.newCovenantRule("x", "y");
        item.setOwnerId("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
