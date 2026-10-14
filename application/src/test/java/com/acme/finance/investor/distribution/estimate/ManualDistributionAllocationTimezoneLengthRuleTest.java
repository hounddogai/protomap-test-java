package com.acme.finance.investor.distribution.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualDistributionAllocationTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        ManualDistributionAllocationTimezoneLengthRule rule = new ManualDistributionAllocationTimezoneLengthRule(16);
        ManualDistributionAllocation item = ManualDistributionAllocations.newManualDistributionAllocation("x", "y");
        item.setTimezone("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
