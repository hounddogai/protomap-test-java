package com.acme.finance.investor.capitalcall.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalCapitalCallMappingUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        GlobalCapitalCallMappingUpdatedAtRangeRule rule = new GlobalCapitalCallMappingUpdatedAtRangeRule(16, 86400);
        GlobalCapitalCallMapping item = GlobalCapitalCallMappings.newGlobalCapitalCallMapping("x", "y");
        item.setUpdatedAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
