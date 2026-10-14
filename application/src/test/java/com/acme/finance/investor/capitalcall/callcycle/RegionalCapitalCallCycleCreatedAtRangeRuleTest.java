package com.acme.finance.investor.capitalcall.callcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalCapitalCallCycleCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        RegionalCapitalCallCycleCreatedAtRangeRule rule = new RegionalCapitalCallCycleCreatedAtRangeRule(3600, 86400);
        RegionalCapitalCallCycle item = RegionalCapitalCallCycles.newRegionalCapitalCallCycle("x", "y");
        item.setCreatedAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
