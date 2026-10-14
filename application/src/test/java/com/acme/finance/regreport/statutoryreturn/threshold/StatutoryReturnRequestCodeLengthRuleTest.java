package com.acme.finance.regreport.statutoryreturn.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnRequestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StatutoryReturnRequestCodeLengthRule rule = new StatutoryReturnRequestCodeLengthRule(86400);
        StatutoryReturnRequest item = StatutoryReturnRequests.newStatutoryReturnRequest("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
