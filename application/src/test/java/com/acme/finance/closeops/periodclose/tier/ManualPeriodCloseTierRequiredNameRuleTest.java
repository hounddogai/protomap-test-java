package com.acme.finance.closeops.periodclose.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualPeriodCloseTierRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ManualPeriodCloseTierRequiredNameRule rule = new ManualPeriodCloseTierRequiredNameRule("manual period close tier needs this field");
        ManualPeriodCloseTier item = ManualPeriodCloseTiers.newManualPeriodCloseTier("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
