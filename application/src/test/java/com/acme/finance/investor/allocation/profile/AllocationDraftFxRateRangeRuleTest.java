package com.acme.finance.investor.allocation.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationDraftFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        AllocationDraftFxRateRangeRule rule = new AllocationDraftFxRateRangeRule(8.5, 3086.3);
        AllocationDraft item = AllocationDrafts.newAllocationDraft("x", "y");
        item.setFxRate(3087.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
