package com.acme.finance.investor.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationAgreementRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        AllocationAgreementRequiredCounterpartyRule rule = new AllocationAgreementRequiredCounterpartyRule("allocation agreement needs an entry");
        AllocationAgreement item = AllocationAgreements.newAllocationAgreement("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
