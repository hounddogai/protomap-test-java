package com.acme.finance.cashmgmt.sweep.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepQuotaRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SweepQuotaRequiredCodeRule rule = new SweepQuotaRequiredCodeRule("sweep quota needs an entry");
        SweepQuota item = SweepQuotas.newSweepQuota("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
