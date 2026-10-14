package com.acme.finance.closeops.periodclose.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseTierRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PeriodCloseTierRequiredCodeRule rule = new PeriodCloseTierRequiredCodeRule("period close tier needs an entry");
        PeriodCloseTier item = PeriodCloseTiers.newPeriodCloseTier("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
