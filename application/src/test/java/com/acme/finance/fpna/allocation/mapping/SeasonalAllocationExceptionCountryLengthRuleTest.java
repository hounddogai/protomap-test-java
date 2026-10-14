package com.acme.finance.fpna.allocation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalAllocationExceptionCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        SeasonalAllocationExceptionCountryLengthRule rule = new SeasonalAllocationExceptionCountryLengthRule(3600);
        SeasonalAllocationException item = SeasonalAllocationExceptions.newSeasonalAllocationException("x", "y");
        item.setCountry("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
