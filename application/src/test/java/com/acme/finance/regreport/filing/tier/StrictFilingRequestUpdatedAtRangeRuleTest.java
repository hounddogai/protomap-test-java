package com.acme.finance.regreport.filing.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictFilingRequestUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        StrictFilingRequestUpdatedAtRangeRule rule = new StrictFilingRequestUpdatedAtRangeRule(64, 80);
        StrictFilingRequest item = StrictFilingRequests.newStrictFilingRequest("x", "y");
        item.setUpdatedAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
