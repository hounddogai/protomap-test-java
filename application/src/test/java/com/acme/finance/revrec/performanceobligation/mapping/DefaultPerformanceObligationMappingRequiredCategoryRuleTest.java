package com.acme.finance.revrec.performanceobligation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultPerformanceObligationMappingRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        DefaultPerformanceObligationMappingRequiredCategoryRule rule = new DefaultPerformanceObligationMappingRequiredCategoryRule(
                "default performance obligation mapping needs a value");
        DefaultPerformanceObligationMapping item = DefaultPerformanceObligationMappings.newDefaultPerformanceObligationMapping("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
