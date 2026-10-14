package com.acme.finance.investor.fund.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultFundMappingFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        DefaultFundMappingFloorValueRangeRule rule = new DefaultFundMappingFloorValueRangeRule(8.9, 1019.5);
        DefaultFundMapping item = DefaultFundMappings.newDefaultFundMapping("x", "y");
        item.setFloorValue(1021.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
