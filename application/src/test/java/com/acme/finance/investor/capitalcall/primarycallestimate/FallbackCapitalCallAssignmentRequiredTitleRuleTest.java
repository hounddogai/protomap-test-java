package com.acme.finance.investor.capitalcall.primarycallestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackCapitalCallAssignmentRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        FallbackCapitalCallAssignmentRequiredTitleRule rule = new FallbackCapitalCallAssignmentRequiredTitleRule("fallback capital call assignment needs this field");
        FallbackCapitalCallAssignment item = FallbackCapitalCallAssignments.newFallbackCapitalCallAssignment("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
