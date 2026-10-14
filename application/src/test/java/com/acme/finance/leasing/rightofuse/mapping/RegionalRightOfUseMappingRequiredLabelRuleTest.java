package com.acme.finance.leasing.rightofuse.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalRightOfUseMappingRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        RegionalRightOfUseMappingRequiredLabelRule rule = new RegionalRightOfUseMappingRequiredLabelRule("regional right of use mapping needs this field");
        RegionalRightOfUseMapping item = RegionalRightOfUseMappings.newRegionalRightOfUseMapping("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
