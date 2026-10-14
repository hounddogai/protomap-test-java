package com.acme.finance.credit.covenant.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackCovenantAssignmentRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        FallbackCovenantAssignmentRequiredRegionRule rule = new FallbackCovenantAssignmentRequiredRegionRule("fallback covenant assignment needs this field");
        FallbackCovenantAssignment item = FallbackCovenantAssignments.newFallbackCovenantAssignment("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
