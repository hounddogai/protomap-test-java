package com.acme.finance.fpna.allocation.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingAllocationSummaryLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        RollingAllocationSummaryLabelLengthRule rule = new RollingAllocationSummaryLabelLengthRule(86400);
        RollingAllocationSummary item = RollingAllocationSummaries.newRollingAllocationSummary("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
