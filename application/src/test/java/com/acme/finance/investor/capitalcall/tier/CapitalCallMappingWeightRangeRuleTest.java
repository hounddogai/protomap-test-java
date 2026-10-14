package com.acme.finance.investor.capitalcall.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallMappingWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        CapitalCallMappingWeightRangeRule rule = new CapitalCallMappingWeightRangeRule(2.9, 4167.4);
        CapitalCallMapping item = CapitalCallMappings.newCapitalCallMapping("x", "y");
        item.setWeight(4168.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
