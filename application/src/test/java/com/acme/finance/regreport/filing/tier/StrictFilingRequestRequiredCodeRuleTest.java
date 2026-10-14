package com.acme.finance.regreport.filing.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictFilingRequestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictFilingRequestRequiredCodeRule rule = new StrictFilingRequestRequiredCodeRule("strict filing request needs an entry");
        StrictFilingRequest item = StrictFilingRequests.newStrictFilingRequest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
