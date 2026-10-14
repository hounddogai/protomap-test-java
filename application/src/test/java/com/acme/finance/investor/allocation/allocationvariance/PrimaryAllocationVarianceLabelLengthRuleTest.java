package com.acme.finance.investor.allocation.allocationvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryAllocationVarianceLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PrimaryAllocationVarianceLabelLengthRule rule = new PrimaryAllocationVarianceLabelLengthRule(120);
        PrimaryAllocationVariance item = PrimaryAllocationVariances.newPrimaryAllocationVariance("x", "y");
        item.setLabel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
