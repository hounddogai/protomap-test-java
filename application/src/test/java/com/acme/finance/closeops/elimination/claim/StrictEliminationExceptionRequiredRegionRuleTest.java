package com.acme.finance.closeops.elimination.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictEliminationExceptionRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        StrictEliminationExceptionRequiredRegionRule rule = new StrictEliminationExceptionRequiredRegionRule("strict elimination exception needs this field");
        StrictEliminationException item = StrictEliminationExceptions.newStrictEliminationException("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
