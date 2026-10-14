package com.acme.finance.taxops.filing.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingRequestQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        FilingRequestQuantityRangeRule rule = new FilingRequestQuantityRangeRule(80, 86400);
        FilingRequest item = FilingRequests.newFilingRequest("x", "y");
        item.setQuantity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
