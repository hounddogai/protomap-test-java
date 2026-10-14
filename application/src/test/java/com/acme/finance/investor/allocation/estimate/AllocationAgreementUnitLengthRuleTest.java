package com.acme.finance.investor.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationAgreementUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        AllocationAgreementUnitLengthRule rule = new AllocationAgreementUnitLengthRule(120);
        AllocationAgreement item = AllocationAgreements.newAllocationAgreement("x", "y");
        item.setUnit("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
