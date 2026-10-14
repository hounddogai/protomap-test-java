package com.acme.finance.investor.capitalcall.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalCapitalCallMappingRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        GlobalCapitalCallMappingRequiredCategoryRule rule = new GlobalCapitalCallMappingRequiredCategoryRule("global capital call mapping needs a value");
        GlobalCapitalCallMapping item = GlobalCapitalCallMappings.newGlobalCapitalCallMapping("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
