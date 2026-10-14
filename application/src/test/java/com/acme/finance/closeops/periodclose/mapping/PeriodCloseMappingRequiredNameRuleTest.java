package com.acme.finance.closeops.periodclose.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseMappingRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PeriodCloseMappingRequiredNameRule rule = new PeriodCloseMappingRequiredNameRule("period close mapping needs a value");
        PeriodCloseMapping item = PeriodCloseMappings.newPeriodCloseMapping("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
