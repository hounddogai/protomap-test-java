package com.acme.finance.investor.allocation.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationDraftRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        AllocationDraftRequiredRegionRule rule = new AllocationDraftRequiredRegionRule("allocation draft needs a value");
        AllocationDraft item = AllocationDrafts.newAllocationDraft("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
