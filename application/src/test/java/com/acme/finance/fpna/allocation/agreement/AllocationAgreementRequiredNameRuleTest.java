package com.acme.finance.fpna.allocation.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationAgreementRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        AllocationAgreementRequiredNameRule rule = new AllocationAgreementRequiredNameRule("allocation agreement needs this field");
        AllocationAgreement item = AllocationAgreements.newAllocationAgreement("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
