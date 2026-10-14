package com.acme.finance.investor.capitalcall.primarycallestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingCapitalCallEstimateNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        RollingCapitalCallEstimateNotesLengthRule rule = new RollingCapitalCallEstimateNotesLengthRule(1000);
        RollingCapitalCallEstimate item = RollingCapitalCallEstimates.newRollingCapitalCallEstimate("x", "y");
        item.setNotes("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
