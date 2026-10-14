package com.acme.finance.investor.capitalcall.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallMappingPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        CapitalCallMappingPrincipalRangeRule rule = new CapitalCallMappingPrincipalRangeRule(2.0, 2974.1);
        CapitalCallMapping item = CapitalCallMappings.newCapitalCallMapping("x", "y");
        item.setPrincipal(2975.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
