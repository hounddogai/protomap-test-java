package com.acme.finance.taxops.filing.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingCycleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FilingCycleRequiredCodeRule rule = new FilingCycleRequiredCodeRule("filing cycle needs this field");
        FilingCycle item = FilingCycles.newFilingCycle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
