package com.acme.finance.taxops.filing.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingRequestTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        FilingRequestTitleLengthRule rule = new FilingRequestTitleLengthRule(120);
        FilingRequest item = FilingRequests.newFilingRequest("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
