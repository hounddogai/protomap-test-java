package com.acme.finance.regreport.filing.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictFilingRequestRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        StrictFilingRequestRequiredTitleRule rule = new StrictFilingRequestRequiredTitleRule("strict filing request needs an entry");
        StrictFilingRequest item = StrictFilingRequests.newStrictFilingRequest("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
