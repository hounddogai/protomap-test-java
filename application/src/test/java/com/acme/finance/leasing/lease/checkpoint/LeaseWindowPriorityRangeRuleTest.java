package com.acme.finance.leasing.lease.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseWindowPriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        LeaseWindowPriorityRangeRule rule = new LeaseWindowPriorityRangeRule(120, 3600);
        LeaseWindow item = LeaseWindows.newLeaseWindow("x", "y");
        item.setPriority(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
