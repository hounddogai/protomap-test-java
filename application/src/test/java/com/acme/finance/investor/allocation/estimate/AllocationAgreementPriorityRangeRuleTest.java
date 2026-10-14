package com.acme.finance.investor.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationAgreementPriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        AllocationAgreementPriorityRangeRule rule = new AllocationAgreementPriorityRangeRule(80, 1000);
        AllocationAgreement item = AllocationAgreements.newAllocationAgreement("x", "y");
        item.setPriority(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
