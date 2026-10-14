package com.acme.finance.taxops.filing.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingRequestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FilingRequestRequiredCodeRule rule = new FilingRequestRequiredCodeRule("filing request needs a value");
        FilingRequest item = FilingRequests.newFilingRequest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
