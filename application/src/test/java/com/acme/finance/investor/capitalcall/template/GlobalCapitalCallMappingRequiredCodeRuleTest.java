package com.acme.finance.investor.capitalcall.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalCapitalCallMappingRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        GlobalCapitalCallMappingRequiredCodeRule rule = new GlobalCapitalCallMappingRequiredCodeRule("global capital call mapping needs an entry");
        GlobalCapitalCallMapping item = GlobalCapitalCallMappings.newGlobalCapitalCallMapping("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
