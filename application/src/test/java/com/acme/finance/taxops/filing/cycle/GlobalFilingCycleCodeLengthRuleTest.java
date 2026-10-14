package com.acme.finance.taxops.filing.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalFilingCycleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        GlobalFilingCycleCodeLengthRule rule = new GlobalFilingCycleCodeLengthRule(1000);
        GlobalFilingCycle item = GlobalFilingCycles.newGlobalFilingCycle("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
