package com.acme.finance.credit.covenant.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantTargetCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        CovenantTargetCounterpartyLengthRule rule = new CovenantTargetCounterpartyLengthRule(32);
        CovenantTarget item = CovenantTargets.newCovenantTarget("x", "y");
        item.setCounterparty("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
