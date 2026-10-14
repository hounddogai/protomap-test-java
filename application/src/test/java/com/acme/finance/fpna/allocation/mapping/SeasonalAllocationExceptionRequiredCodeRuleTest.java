package com.acme.finance.fpna.allocation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalAllocationExceptionRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SeasonalAllocationExceptionRequiredCodeRule rule = new SeasonalAllocationExceptionRequiredCodeRule("seasonal allocation exception needs an entry");
        SeasonalAllocationException item = SeasonalAllocationExceptions.newSeasonalAllocationException("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
