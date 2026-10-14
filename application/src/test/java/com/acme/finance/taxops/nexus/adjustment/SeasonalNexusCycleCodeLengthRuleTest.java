package com.acme.finance.taxops.nexus.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalNexusCycleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SeasonalNexusCycleCodeLengthRule rule = new SeasonalNexusCycleCodeLengthRule(86400);
        SeasonalNexusCycle item = SeasonalNexusCycles.newSeasonalNexusCycle("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
