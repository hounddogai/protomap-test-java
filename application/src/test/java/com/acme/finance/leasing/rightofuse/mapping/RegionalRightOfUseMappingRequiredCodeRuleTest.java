package com.acme.finance.leasing.rightofuse.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalRightOfUseMappingRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RegionalRightOfUseMappingRequiredCodeRule rule = new RegionalRightOfUseMappingRequiredCodeRule("regional right of use mapping needs an entry");
        RegionalRightOfUseMapping item = RegionalRightOfUseMappings.newRegionalRightOfUseMapping("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
