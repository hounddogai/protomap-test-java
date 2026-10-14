package com.acme.finance.fpna.allocation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalAllocationExceptionRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        SeasonalAllocationExceptionRequiredNameRule rule = new SeasonalAllocationExceptionRequiredNameRule("seasonal allocation exception needs a value");
        SeasonalAllocationException item = SeasonalAllocationExceptions.newSeasonalAllocationException("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
