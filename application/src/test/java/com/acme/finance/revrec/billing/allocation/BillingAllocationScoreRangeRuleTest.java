package com.acme.finance.revrec.billing.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingAllocationScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        BillingAllocationScoreRangeRule rule = new BillingAllocationScoreRangeRule(2.7, 3268.2);
        BillingAllocation item = BillingAllocations.newBillingAllocation("x", "y");
        item.setScore(3269.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
