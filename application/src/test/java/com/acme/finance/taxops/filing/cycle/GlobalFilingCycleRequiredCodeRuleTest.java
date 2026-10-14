package com.acme.finance.taxops.filing.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalFilingCycleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        GlobalFilingCycleRequiredCodeRule rule = new GlobalFilingCycleRequiredCodeRule("global filing cycle needs an entry");
        GlobalFilingCycle item = GlobalFilingCycles.newGlobalFilingCycle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
