package com.acme.finance.credit.covenant.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackCovenantAssignmentRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        FallbackCovenantAssignmentRequiredLabelRule rule = new FallbackCovenantAssignmentRequiredLabelRule("fallback covenant assignment needs an entry");
        FallbackCovenantAssignment item = FallbackCovenantAssignments.newFallbackCovenantAssignment("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
