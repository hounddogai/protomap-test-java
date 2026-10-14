package com.acme.finance.fpna.allocation.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationAgreementScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        AllocationAgreementScoreRangeRule rule = new AllocationAgreementScoreRangeRule(8.0, 813.3);
        AllocationAgreement item = AllocationAgreements.newAllocationAgreement("x", "y");
        item.setScore(814.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
