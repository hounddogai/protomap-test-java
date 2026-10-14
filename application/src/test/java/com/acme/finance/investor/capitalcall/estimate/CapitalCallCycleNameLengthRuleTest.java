package com.acme.finance.investor.capitalcall.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallCycleNameLengthRuleTest {
    @Test
    void flagsALongName() {
        CapitalCallCycleNameLengthRule rule = new CapitalCallCycleNameLengthRule(3600);
        CapitalCallCycle item = CapitalCallCycles.newCapitalCallCycle("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
