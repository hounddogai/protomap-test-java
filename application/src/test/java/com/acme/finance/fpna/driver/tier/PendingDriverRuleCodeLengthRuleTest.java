package com.acme.finance.fpna.driver.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingDriverRuleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PendingDriverRuleCodeLengthRule rule = new PendingDriverRuleCodeLengthRule(86400);
        PendingDriverRule item = PendingDriverRules.newPendingDriverRule("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
