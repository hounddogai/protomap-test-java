package com.acme.finance.fpna.allocation.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingAllocationSummaryRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RollingAllocationSummaryRequiredCodeRule rule = new RollingAllocationSummaryRequiredCodeRule("rolling allocation summary needs an entry");
        RollingAllocationSummary item = RollingAllocationSummaries.newRollingAllocationSummary("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
