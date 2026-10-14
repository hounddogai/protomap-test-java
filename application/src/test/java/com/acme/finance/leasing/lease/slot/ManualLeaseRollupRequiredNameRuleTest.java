package com.acme.finance.leasing.lease.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualLeaseRollupRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ManualLeaseRollupRequiredNameRule rule = new ManualLeaseRollupRequiredNameRule("manual lease rollup needs an entry");
        ManualLeaseRollup item = ManualLeaseRollups.newManualLeaseRollup("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
