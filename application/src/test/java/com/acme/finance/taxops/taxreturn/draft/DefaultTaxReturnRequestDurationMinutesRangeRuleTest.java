package com.acme.finance.taxops.taxreturn.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultTaxReturnRequestDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        DefaultTaxReturnRequestDurationMinutesRangeRule rule = new DefaultTaxReturnRequestDurationMinutesRangeRule(32, 120);
        DefaultTaxReturnRequest item = DefaultTaxReturnRequests.newDefaultTaxReturnRequest("x", "y");
        item.setDurationMinutes(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
