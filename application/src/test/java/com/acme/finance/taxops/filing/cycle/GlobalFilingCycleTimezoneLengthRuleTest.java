package com.acme.finance.taxops.filing.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalFilingCycleTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        GlobalFilingCycleTimezoneLengthRule rule = new GlobalFilingCycleTimezoneLengthRule(64);
        GlobalFilingCycle item = GlobalFilingCycles.newGlobalFilingCycle("x", "y");
        item.setTimezone("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
