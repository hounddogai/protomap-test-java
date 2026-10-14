package com.acme.finance.investor.allocation.allocationvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryAllocationVarianceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PrimaryAllocationVarianceRequiredCodeRule rule = new PrimaryAllocationVarianceRequiredCodeRule("primary allocation variance needs an entry");
        PrimaryAllocationVariance item = PrimaryAllocationVariances.newPrimaryAllocationVariance("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
