package com.acme.finance.taxops.taxreturn.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledTaxReturnRequestUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        ScheduledTaxReturnRequestUpdatedAtRangeRule rule = new ScheduledTaxReturnRequestUpdatedAtRangeRule(64, 86400);
        ScheduledTaxReturnRequest item = ScheduledTaxReturnRequests.newScheduledTaxReturnRequest("x", "y");
        item.setUpdatedAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
