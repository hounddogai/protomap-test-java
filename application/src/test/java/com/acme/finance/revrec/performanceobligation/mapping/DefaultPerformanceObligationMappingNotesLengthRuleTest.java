package com.acme.finance.revrec.performanceobligation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultPerformanceObligationMappingNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        DefaultPerformanceObligationMappingNotesLengthRule rule = new DefaultPerformanceObligationMappingNotesLengthRule(1000);
        DefaultPerformanceObligationMapping item = DefaultPerformanceObligationMappings.newDefaultPerformanceObligationMapping("x", "y");
        item.setNotes("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
