package com.acme.finance.closeops.periodclose.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualPeriodCloseTierRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ManualPeriodCloseTierRequiredCodeRule rule = new ManualPeriodCloseTierRequiredCodeRule("manual period close tier needs this field");
        ManualPeriodCloseTier item = ManualPeriodCloseTiers.newManualPeriodCloseTier("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
