package com.acme.finance.closeops.elimination.eliminationpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackEliminationExceptionTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        FallbackEliminationExceptionTenorDaysRangeRule rule = new FallbackEliminationExceptionTenorDaysRangeRule(16, 3600);
        FallbackEliminationException item = FallbackEliminationExceptions.newFallbackEliminationException("x", "y");
        item.setTenorDays(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
