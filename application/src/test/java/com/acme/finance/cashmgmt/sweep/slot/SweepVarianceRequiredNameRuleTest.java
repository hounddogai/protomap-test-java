package com.acme.finance.cashmgmt.sweep.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepVarianceRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        SweepVarianceRequiredNameRule rule = new SweepVarianceRequiredNameRule("sweep variance needs an entry");
        SweepVariance item = SweepVariances.newSweepVariance("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
