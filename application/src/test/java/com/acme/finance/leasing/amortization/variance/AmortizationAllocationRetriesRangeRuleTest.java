package com.acme.finance.leasing.amortization.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationAllocationRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        AmortizationAllocationRetriesRangeRule rule = new AmortizationAllocationRetriesRangeRule(16, 1000);
        AmortizationAllocation item = AmortizationAllocations.newAmortizationAllocation("x", "y");
        item.setRetries(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
