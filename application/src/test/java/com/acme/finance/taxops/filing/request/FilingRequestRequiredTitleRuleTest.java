package com.acme.finance.taxops.filing.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingRequestRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        FilingRequestRequiredTitleRule rule = new FilingRequestRequiredTitleRule("filing request needs an entry");
        FilingRequest item = FilingRequests.newFilingRequest("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
