package com.acme.finance.taxops.taxreturn.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledTaxReturnRequestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ScheduledTaxReturnRequestCodeLengthRule rule = new ScheduledTaxReturnRequestCodeLengthRule(32);
        ScheduledTaxReturnRequest item = ScheduledTaxReturnRequests.newScheduledTaxReturnRequest("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
