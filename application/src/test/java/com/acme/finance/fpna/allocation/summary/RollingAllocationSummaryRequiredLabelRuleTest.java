package com.acme.finance.fpna.allocation.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingAllocationSummaryRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        RollingAllocationSummaryRequiredLabelRule rule = new RollingAllocationSummaryRequiredLabelRule("rolling allocation summary needs an entry");
        RollingAllocationSummary item = RollingAllocationSummaries.newRollingAllocationSummary("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
