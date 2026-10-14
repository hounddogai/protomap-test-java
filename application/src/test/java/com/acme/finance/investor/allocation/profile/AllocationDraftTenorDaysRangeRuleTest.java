package com.acme.finance.investor.allocation.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationDraftTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        AllocationDraftTenorDaysRangeRule rule = new AllocationDraftTenorDaysRangeRule(64, 86400);
        AllocationDraft item = AllocationDrafts.newAllocationDraft("x", "y");
        item.setTenorDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
