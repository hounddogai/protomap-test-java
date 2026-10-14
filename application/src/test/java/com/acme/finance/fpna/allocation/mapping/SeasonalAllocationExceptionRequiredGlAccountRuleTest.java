package com.acme.finance.fpna.allocation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalAllocationExceptionRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        SeasonalAllocationExceptionRequiredGlAccountRule rule = new SeasonalAllocationExceptionRequiredGlAccountRule("seasonal allocation exception needs this field");
        SeasonalAllocationException item = SeasonalAllocationExceptions.newSeasonalAllocationException("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
