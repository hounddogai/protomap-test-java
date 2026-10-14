package com.acme.finance.investor.fund.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualFundMappingRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ManualFundMappingRequiredLabelRule rule = new ManualFundMappingRequiredLabelRule("manual fund mapping needs a value");
        ManualFundMapping item = ManualFundMappings.newManualFundMapping("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
