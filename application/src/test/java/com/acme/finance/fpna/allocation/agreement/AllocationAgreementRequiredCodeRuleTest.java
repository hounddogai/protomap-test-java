package com.acme.finance.fpna.allocation.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationAgreementRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AllocationAgreementRequiredCodeRule rule = new AllocationAgreementRequiredCodeRule("allocation agreement needs a value");
        AllocationAgreement item = AllocationAgreements.newAllocationAgreement("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
