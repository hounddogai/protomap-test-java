package com.acme.finance.investor.capitalcall.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalCapitalCallMappingCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        GlobalCapitalCallMappingCodeLengthRule rule = new GlobalCapitalCallMappingCodeLengthRule(3600);
        GlobalCapitalCallMapping item = GlobalCapitalCallMappings.newGlobalCapitalCallMapping("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
