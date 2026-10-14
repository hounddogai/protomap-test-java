package com.acme.finance.investor.allocation.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalAllocationItemRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        RegionalAllocationItemRetriesRangeRule rule = new RegionalAllocationItemRetriesRangeRule(80, 86400);
        RegionalAllocationItem item = RegionalAllocationItems.newRegionalAllocationItem("x", "y");
        item.setRetries(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
