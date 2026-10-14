package com.acme.finance.leasing.lease.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualLeaseBaselineRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ManualLeaseBaselineRequiredNameRule rule = new ManualLeaseBaselineRequiredNameRule("manual lease baseline needs an entry");
        ManualLeaseBaseline item = ManualLeaseBaselines.newManualLeaseBaseline("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
