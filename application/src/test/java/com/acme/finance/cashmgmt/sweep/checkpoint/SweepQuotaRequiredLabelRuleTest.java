package com.acme.finance.cashmgmt.sweep.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepQuotaRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        SweepQuotaRequiredLabelRule rule = new SweepQuotaRequiredLabelRule("sweep quota needs a value");
        SweepQuota item = SweepQuotas.newSweepQuota("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
