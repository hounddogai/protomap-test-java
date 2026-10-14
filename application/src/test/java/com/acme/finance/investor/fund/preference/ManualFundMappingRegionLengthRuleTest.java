package com.acme.finance.investor.fund.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualFundMappingRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        ManualFundMappingRegionLengthRule rule = new ManualFundMappingRegionLengthRule(120);
        ManualFundMapping item = ManualFundMappings.newManualFundMapping("x", "y");
        item.setRegion("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
