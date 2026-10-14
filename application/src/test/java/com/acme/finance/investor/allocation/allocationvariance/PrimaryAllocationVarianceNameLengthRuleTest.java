package com.acme.finance.investor.allocation.allocationvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryAllocationVarianceNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PrimaryAllocationVarianceNameLengthRule rule = new PrimaryAllocationVarianceNameLengthRule(86400);
        PrimaryAllocationVariance item = PrimaryAllocationVariances.newPrimaryAllocationVariance("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
