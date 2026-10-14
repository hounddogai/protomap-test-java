package com.acme.finance.taxops.filing.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingCycleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FilingCycleCodeLengthRule rule = new FilingCycleCodeLengthRule(86400);
        FilingCycle item = FilingCycles.newFilingCycle("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
