package com.acme.finance.investor.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationAgreementRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        AllocationAgreementRequiredUnitRule rule = new AllocationAgreementRequiredUnitRule("allocation agreement needs a value");
        AllocationAgreement item = AllocationAgreements.newAllocationAgreement("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
