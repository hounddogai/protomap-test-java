package com.acme.finance.revrec.performanceobligation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultPerformanceObligationMappingRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        DefaultPerformanceObligationMappingRequiredLabelRule rule = new DefaultPerformanceObligationMappingRequiredLabelRule(
                "default performance obligation mapping needs this field");
        DefaultPerformanceObligationMapping item = DefaultPerformanceObligationMappings.newDefaultPerformanceObligationMapping("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
