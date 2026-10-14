package com.acme.finance.closeops.elimination.eliminationpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackEliminationExceptionRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        FallbackEliminationExceptionRequiredCostCenterRule rule = new FallbackEliminationExceptionRequiredCostCenterRule("fallback elimination exception needs an entry");
        FallbackEliminationException item = FallbackEliminationExceptions.newFallbackEliminationException("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
