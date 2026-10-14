package com.acme.finance.credit.limitbreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachTargetCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        LimitBreachTargetCounterpartyLengthRule rule = new LimitBreachTargetCounterpartyLengthRule(3600);
        LimitBreachTarget item = LimitBreachTargets.newLimitBreachTarget("x", "y");
        item.setCounterparty("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
