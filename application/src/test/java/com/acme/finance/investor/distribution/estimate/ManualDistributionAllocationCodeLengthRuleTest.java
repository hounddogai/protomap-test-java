package com.acme.finance.investor.distribution.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualDistributionAllocationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ManualDistributionAllocationCodeLengthRule rule = new ManualDistributionAllocationCodeLengthRule(3600);
        ManualDistributionAllocation item = ManualDistributionAllocations.newManualDistributionAllocation("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
