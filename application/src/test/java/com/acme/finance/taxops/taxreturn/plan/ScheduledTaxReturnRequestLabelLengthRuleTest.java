package com.acme.finance.taxops.taxreturn.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledTaxReturnRequestLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ScheduledTaxReturnRequestLabelLengthRule rule = new ScheduledTaxReturnRequestLabelLengthRule(1000);
        ScheduledTaxReturnRequest item = ScheduledTaxReturnRequests.newScheduledTaxReturnRequest("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
