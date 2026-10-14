package com.acme.finance.credit.covenant.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantCycleRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        CovenantCycleRequiredCurrencyRule rule = new CovenantCycleRequiredCurrencyRule("covenant cycle needs an entry");
        CovenantCycle item = CovenantCycles.newCovenantCycle("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
