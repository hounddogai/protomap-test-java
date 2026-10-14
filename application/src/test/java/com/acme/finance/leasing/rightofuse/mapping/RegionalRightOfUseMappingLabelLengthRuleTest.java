package com.acme.finance.leasing.rightofuse.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalRightOfUseMappingLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        RegionalRightOfUseMappingLabelLengthRule rule = new RegionalRightOfUseMappingLabelLengthRule(32);
        RegionalRightOfUseMapping item = RegionalRightOfUseMappings.newRegionalRightOfUseMapping("x", "y");
        item.setLabel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
