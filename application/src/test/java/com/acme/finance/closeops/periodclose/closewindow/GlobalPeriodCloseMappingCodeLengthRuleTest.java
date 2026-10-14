package com.acme.finance.closeops.periodclose.closewindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalPeriodCloseMappingCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        GlobalPeriodCloseMappingCodeLengthRule rule = new GlobalPeriodCloseMappingCodeLengthRule(120);
        GlobalPeriodCloseMapping item = GlobalPeriodCloseMappings.newGlobalPeriodCloseMapping("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
