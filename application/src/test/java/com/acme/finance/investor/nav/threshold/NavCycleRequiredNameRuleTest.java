package com.acme.finance.investor.nav.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavCycleRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        NavCycleRequiredNameRule rule = new NavCycleRequiredNameRule("nav cycle needs a value");
        NavCycle item = NavCycles.newNavCycle("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
